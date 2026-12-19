const DB_NAME = 'readwise-ai-offline';
const DB_VERSION = 1;

function openDB() {
  return new Promise((resolve, reject) => {
    if (!('indexedDB' in window)) return reject(new Error('Offline storage is not supported in this browser.'));
    const request = indexedDB.open(DB_NAME, DB_VERSION);
    request.onupgradeneeded = () => {
      const db = request.result;
      if (!db.objectStoreNames.contains('passages')) db.createObjectStore('passages', { keyPath: 'id' });
      if (!db.objectStoreNames.contains('attempts')) db.createObjectStore('attempts', { keyPath: 'localId' });
    };
    request.onsuccess = () => resolve(request.result);
    request.onerror = () => reject(request.error);
  });
}

async function store(name, mode, action) {
  const db = await openDB();
  return new Promise((resolve, reject) => {
    const tx = db.transaction(name, mode);
    const result = action(tx.objectStore(name));
    tx.oncomplete = () => { db.close(); resolve(result?.result); };
    tx.onerror = () => { db.close(); reject(tx.error); };
    tx.onabort = () => { db.close(); reject(tx.error); };
  });
}

export const savePassage = passage => store('passages', 'readwrite', s => s.put({ ...passage, savedAt: new Date().toISOString() }));
export const removePassage = id => store('passages', 'readwrite', s => s.delete(id));
export const getPassages = async () => {
  const db = await openDB();
  return new Promise((resolve, reject) => {
    const tx = db.transaction('passages', 'readonly');
    const req = tx.objectStore('passages').getAll();
    req.onsuccess = () => { db.close(); resolve(req.result || []); };
    req.onerror = () => { db.close(); reject(req.error); };
  });
};
export const savePendingAttempt = attempt => store('attempts', 'readwrite', s => s.put({ ...attempt, localId: attempt.localId || `${Date.now()}-${Math.random()}`, status: 'PENDING', createdAt: new Date().toISOString() }));
export const getPendingAttempts = async () => {
  const db = await openDB();
  return new Promise((resolve, reject) => {
    const tx = db.transaction('attempts', 'readonly');
    const req = tx.objectStore('attempts').getAll();
    req.onsuccess = () => { db.close(); resolve((req.result || []).filter(a => a.status === 'PENDING')); };
    req.onerror = () => { db.close(); reject(req.error); };
  });
};
export const markAttemptSynced = localId => store('attempts', 'readwrite', s => s.delete(localId));
