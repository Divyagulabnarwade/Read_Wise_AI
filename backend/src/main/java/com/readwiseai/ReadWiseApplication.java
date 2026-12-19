package com.readwiseai;

import com.readwiseai.data.PassageRepository;
import com.readwiseai.model.Passage;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ReadWiseApplication {
    public static void main(String[] args) { SpringApplication.run(ReadWiseApplication.class, args); }

    @Bean
    CommandLineRunner seed(PassageRepository repo) {
        return args -> {
            addIfMissing(repo, new Passage("A Helpful Bird", "English", "3-7", "EASY", "A small bird sits on a tree. It sees a seed and eats it. The bird sings a happy song."));
            addIfMissing(repo, new Passage("The Green Garden", "English", "8-11", "MEDIUM", "A garden needs sunlight, water and care. Children can grow vegetables and protect small insects."));
            addIfMissing(repo, new Passage("Learning Every Day", "English", "12-15", "HARD", "Reading regularly builds vocabulary, strengthens understanding and encourages independent learning."));
            addIfMissing(repo, new Passage("Ideas That Shape Tomorrow", "English", "16+", "ADVANCED", "Scientific curiosity and thoughtful collaboration help communities solve complex challenges. Evaluating evidence, questioning assumptions and communicating clearly are essential skills for responsible innovation."));
            addIfMissing(repo, new Passage("చిన్న పక్షి", "Telugu", "3-7", "EASY", "చిన్న పక్షి చెట్టుపై కూర్చుంది. అది ఒక గింజను తిని పాట పాడింది."));
            addIfMissing(repo, new Passage("మన భవిష్యత్తు", "Telugu", "16+", "ADVANCED", "విద్య, పరిశోధన మరియు సహకారం సమాజ అభివృద్ధికి ఎంతో అవసరం. కొత్త ఆలోచనలను పరిశీలించి, ఆధారాలతో నిర్ణయాలు తీసుకోవడం ప్రతి ఒక్కరికీ ఉపయోగకరమైన నైపుణ్యం."));
            addIfMissing(repo, new Passage("मेरा विद्यालय", "Hindi", "8-11", "EASY", "मेरा विद्यालय सुंदर है। वहाँ हम पढ़ते हैं, खेलते हैं और नई बातें सीखते हैं।"));
            addIfMissing(repo, new Passage("నా కుటుంబం", "Telugu", "8-11", "EASY", "నా కుటుంబంలో నలుగురు సభ్యులు ఉన్నారు. మేము అందరం కలిసి ఉంటాము. ప్రతి రోజు ఒకరికొకరం సహాయం చేసుకుంటాము."));
            addIfMissing(repo, new Passage("ప్రకృతి అందాలు", "Telugu", "12-15", "MEDIUM", "ప్రకృతి మనకు స్వచ్ఛమైన గాలి, నీరు మరియు ఆహారాన్ని అందిస్తుంది. చెట్లను కాపాడటం, నీటిని పొదుపు చేయటం మన బాధ్యత."));
            addIfMissing(repo, new Passage("मेरा परिवार", "Hindi", "3-7", "EASY", "मेरा परिवार प्यारा है। हम सब मिलकर रहते हैं।"));
            addIfMissing(repo, new Passage("पेड़ों का महत्व", "Hindi", "12-15", "MEDIUM", "पेड़ हमें शुद्ध हवा, फल और छाया देते हैं। हमें अधिक पेड़ लगाने चाहिए और प्रकृति की रक्षा करनी चाहिए।"));
            addIfMissing(repo, new Passage("ज्ञान और प्रगति", "Hindi", "16+", "ADVANCED", "शिक्षा व्यक्ति को सोचने, प्रश्न पूछने और समस्याओं का समाधान खोजने की क्षमता देती है। निरंतर सीखना समाज की प्रगति और जिम्मेदार नागरिकता के लिए आवश्यक है।"));
            addIfMissing(repo, new Passage("میرا باغ", "Urdu", "12-15", "MEDIUM", "میرا باغ خوبصورت ہے۔ وہاں رنگ برنگے پھول اور سبز پودے ہیں۔"));
            // Additional short and longer practice passages so every language and age band has variety.
            addIfMissing(repo, new Passage("The Little Cat", "English", "3-7", "EASY", "A little cat sits near the door. It sees a ball and starts to play. The cat is happy."));
            addIfMissing(repo, new Passage("A Sunny Day", "English", "3-7", "EASY", "The sun is bright today. Birds fly over the garden. We play outside with our friends."));
            addIfMissing(repo, new Passage("A Day at the Park", "English", "8-11", "EASY", "Ravi visits the park with his sister. They see tall trees, colourful flowers and busy butterflies. They keep the park clean."));
            addIfMissing(repo, new Passage("The Clever Ant", "English", "8-11", "EASY", "An ant finds a crumb near a path. It calls its friends, and together they carry the food home. Teamwork makes the task easier."));
            addIfMissing(repo, new Passage("Protecting Water", "English", "12-15", "MEDIUM", "Fresh water is important for every living thing. We can protect it by fixing leaking taps, collecting rainwater and avoiding waste."));
            addIfMissing(repo, new Passage("The Power of Reading", "English", "12-15", "MEDIUM", "Books introduce readers to new ideas and different experiences. A regular reading habit improves vocabulary, concentration and confidence."));
            addIfMissing(repo, new Passage("Technology and Society", "English", "16+", "ADVANCED", "Technology can improve access to education, healthcare and public services. Responsible innovation requires privacy, fairness and careful evaluation of its effects."));
            addIfMissing(repo, new Passage("A Greener Future", "English", "16+", "ADVANCED", "Communities can respond to environmental challenges through clean energy, thoughtful planning and shared responsibility. Small practical choices can support long-term change."));

            addIfMissing(repo, new Passage("చిన్న కుక్కపిల్ల", "Telugu", "3-7", "EASY", "ఒక చిన్న కుక్కపిల్ల ఇంటి దగ్గర ఆడుకుంటోంది. అది బంతిని చూసి ఆనందంగా పరుగెత్తింది."));
            addIfMissing(repo, new Passage("నా పాఠశాల", "Telugu", "3-7", "EASY", "నా పాఠశాల చాలా బాగుంటుంది. నేను ప్రతి రోజు కొత్త విషయాలు నేర్చుకుంటాను. నా స్నేహితులతో కలిసి ఆడుకుంటాను."));
            addIfMissing(repo, new Passage("మన తోట", "Telugu", "8-11", "EASY", "మా ఇంటి వెనుక చిన్న తోట ఉంది. అందులో పూల మొక్కలు మరియు కూరగాయలు పెరుగుతాయి. మేము ప్రతిరోజూ వాటికి నీళ్లు పోస్తాము."));
            addIfMissing(repo, new Passage("సహాయం చేసే స్నేహితుడు", "Telugu", "8-11", "EASY", "రాము తన స్నేహితుడికి పుస్తకాలు సర్దడంలో సహాయం చేశాడు. ఇద్దరూ కలిసి పని పూర్తి చేశారు. సహాయం చేయడం మంచి అలవాటు."));
            addIfMissing(repo, new Passage("నీటి విలువ", "Telugu", "12-15", "MEDIUM", "నీరు మన జీవితానికి ఎంతో అవసరం. వర్షపు నీటిని నిల్వ చేయడం, కుళాయిలను సరిచేయడం ద్వారా నీటిని ఆదా చేయవచ్చు."));
            addIfMissing(repo, new Passage("చదువుతో అభివృద్ధి", "Telugu", "12-15", "MEDIUM", "చదువు మన ఆలోచనా శక్తిని పెంచుతుంది. కొత్త విషయాలను తెలుసుకోవడానికి, సమస్యలను పరిష్కరించడానికి మరియు మంచి నిర్ణయాలు తీసుకోవడానికి ఇది సహాయపడుతుంది."));
            addIfMissing(repo, new Passage("సాంకేతికత మరియు బాధ్యత", "Telugu", "16+", "ADVANCED", "సాంకేతికత విద్య, వైద్యం మరియు సమాచార రంగాల్లో అనేక అవకాశాలను కల్పిస్తోంది. దాన్ని ఉపయోగించేటప్పుడు గోప్యత, భద్రత మరియు సమానత్వాన్ని కాపాడటం అవసరం."));
            addIfMissing(repo, new Passage("పర్యావరణ పరిరక్షణ", "Telugu", "16+", "ADVANCED", "పర్యావరణ సమతుల్యతను కాపాడటం ప్రతి సమాజం యొక్క బాధ్యత. చెట్లను పెంచడం, వనరులను పొదుపుగా వినియోగించడం మరియు పరిశుభ్రతను పాటించడం భవిష్యత్తుకు మేలు చేస్తాయి."));

            addIfMissing(repo, new Passage("लाल गेंद", "Hindi", "3-7", "EASY", "मेरे पास एक लाल गेंद है। मैं अपने मित्र के साथ खेलता हूँ। हम दोनों बहुत खुश हैं।"));
            addIfMissing(repo, new Passage("सुबह की सैर", "Hindi", "3-7", "EASY", "सुबह हवा ठंडी होती है। पक्षी मीठे गीत गाते हैं। हम बगीचे में टहलते हैं।"));
            addIfMissing(repo, new Passage("हमारा बगीचा", "Hindi", "8-11", "EASY", "हमारे घर के पास एक सुंदर बगीचा है। वहाँ कई पेड़ और रंगीन फूल हैं। बच्चे वहाँ खेलते हैं और पौधों को पानी देते हैं।"));
            addIfMissing(repo, new Passage("ईमानदार बच्चा", "Hindi", "8-11", "EASY", "अमन को रास्ते में एक पेंसिल मिली। उसने उसे अपने शिक्षक को दे दिया। शिक्षक ने उसकी ईमानदारी की प्रशंसा की।"));
            addIfMissing(repo, new Passage("स्वच्छ वातावरण", "Hindi", "12-15", "MEDIUM", "स्वच्छ वातावरण अच्छे स्वास्थ्य के लिए आवश्यक है। कचरे को सही स्थान पर डालना और पेड़ लगाना हम सभी की जिम्मेदारी है।"));
            addIfMissing(repo, new Passage("समय का महत्व", "Hindi", "12-15", "MEDIUM", "समय का सही उपयोग सफलता की दिशा में पहला कदम है। नियमित अभ्यास और योजना से कठिन कार्य भी आसान हो सकते हैं।"));
            addIfMissing(repo, new Passage("डिजिटल शिक्षा", "Hindi", "16+", "ADVANCED", "डिजिटल शिक्षा विद्यार्थियों को ज्ञान के अनेक स्रोतों तक पहुँच देती है। इसके साथ सुरक्षित इंटरनेट उपयोग और जानकारी की विश्वसनीयता जाँचना भी महत्वपूर्ण है।"));
            addIfMissing(repo, new Passage("सामाजिक सहयोग", "Hindi", "16+", "ADVANCED", "समाज की प्रगति में सहयोग और संवाद की महत्वपूर्ण भूमिका होती है। अलग-अलग विचारों का सम्मान करके हम बेहतर और समावेशी समाधान खोज सकते हैं।"));

            addIfMissing(repo, new Passage("میری کتاب", "Urdu", "3-7", "EASY", "یہ میری کتاب ہے۔ میں روز اسے پڑھتا ہوں۔ مجھے نئی کہانیاں اچھی لگتی ہیں۔"));
            addIfMissing(repo, new Passage("خوبصورت پھول", "Urdu", "3-7", "EASY", "باغ میں خوبصورت پھول کھلے ہیں۔ تتلیاں ان کے پاس اڑتی ہیں۔ بچے انہیں دیکھ کر خوش ہوتے ہیں۔"));
            addIfMissing(repo, new Passage("میرا اسکول", "Urdu", "8-11", "EASY", "میرا اسکول صاف اور خوبصورت ہے۔ ہم وہاں پڑھتے، کھیلتے اور نئی باتیں سیکھتے ہیں۔ ہمارے استاد ہماری مدد کرتے ہیں۔"));
            addIfMissing(repo, new Passage("اچھا دوست", "Urdu", "8-11", "EASY", "اچھا دوست مشکل وقت میں مدد کرتا ہے۔ ہمیں دوسروں کے ساتھ نرمی اور ایمانداری سے پیش آنا چاہیے۔"));
            addIfMissing(repo, new Passage("پانی کی حفاظت", "Urdu", "12-15", "MEDIUM", "پانی زندگی کے لیے بہت ضروری ہے۔ ہمیں نل بند رکھنا چاہیے اور بارش کے پانی کو محفوظ کرنے کی کوشش کرنی چاہیے۔"));
            addIfMissing(repo, new Passage("مطالعے کی عادت", "Urdu", "12-15", "MEDIUM", "روزانہ مطالعہ کرنے سے علم میں اضافہ ہوتا ہے۔ کتابیں نئی سوچ پیدا کرتی ہیں اور زبان کو بہتر بنانے میں مدد دیتی ہیں۔"));
            addIfMissing(repo, new Passage("تعلیم اور ٹیکنالوجی", "Urdu", "16+", "ADVANCED", "ٹیکنالوجی نے تعلیم کے نئے راستے کھولے ہیں۔ اس کے مؤثر استعمال کے لیے معلومات کی درستگی، رازداری اور ذمہ داری کو اہمیت دینا ضروری ہے۔"));
            addIfMissing(repo, new Passage("ماحول کی ذمہ داری", "Urdu", "16+", "ADVANCED", "ماحول کا تحفظ ہم سب کی مشترکہ ذمہ داری ہے۔ درخت لگانا، پانی بچانا اور قدرتی وسائل کا محتاط استعمال آنے والی نسلوں کے لیے فائدہ مند ہے۔"));

            // Structured three-level pathway: three multi-paragraph passages per language and level.
            addIfMissing(repo, new Passage("The Red Kite", "English", "ALL", "EASY", "A red kite flies in the blue sky.\n\nMina holds the string carefully.\n\nThe wind moves the kite higher.\n\nMina smiles and waves to her friend."));
            addIfMissing(repo, new Passage("A Visit to the Farm", "English", "ALL", "EASY", "We visit a farm on Sunday.\n\nA cow eats green grass near the barn.\n\nDucks walk beside a small pond.\n\nThe farmer gives us fresh fruit."));
            addIfMissing(repo, new Passage("The Lost Puppy", "English", "ALL", "EASY", "A little puppy walks near the gate.\n\nIt cannot find its way home.\n\nA kind boy reads the puppy’s name tag.\n\nHe takes it safely back to its family."));
            addIfMissing(repo, new Passage("The Community Garden", "English", "ALL", "MEDIUM", "A group of neighbours starts a garden.\n\nThey prepare the soil and plant vegetables in neat rows.\n\nEach family takes turns watering the young plants.\n\nSoon, the garden provides fresh food and brings people together."));
            addIfMissing(repo, new Passage("A Library of Ideas", "English", "ALL", "MEDIUM", "The school library contains stories, science books and biographies.\n\nStudents choose books that match their interests.\n\nThey discuss new ideas and record useful facts in notebooks.\n\nReading helps them become curious and confident learners."));
            addIfMissing(repo, new Passage("Saving the Lake", "English", "ALL", "MEDIUM", "A lake near the town becomes polluted with plastic waste.\n\nStudents organise a clean-up with local volunteers.\n\nThey place signs near the water and explain why litter harms wildlife.\n\nTheir regular efforts help the lake become healthier."));
            addIfMissing(repo, new Passage("The Power of Renewable Energy", "English", "ALL", "HARD", "Many communities are exploring renewable sources of energy.\n\nSolar panels convert sunlight into electricity, while wind turbines use moving air.\n\nThese technologies can reduce pollution when they are planned and maintained responsibly.\n\nA balanced energy system also requires storage, reliable networks and thoughtful public decisions."));
            addIfMissing(repo, new Passage("Understanding Biodiversity", "English", "ALL", "HARD", "Biodiversity describes the variety of living organisms in an environment.\n\nDifferent species depend on one another for food, shelter and reproduction.\n\nWhen habitats disappear, the balance of an ecosystem can be disturbed.\n\nProtecting natural spaces helps preserve resources that future generations will need."));
            addIfMissing(repo, new Passage("Thinking Before Sharing", "English", "ALL", "HARD", "Online information can travel quickly, but not every message is accurate.\n\nReaders should check the source, date and evidence before sharing a claim.\n\nComparing reliable reports can reveal missing context or misleading statements.\n\nResponsible digital citizens pause, verify information and communicate respectfully."));
            addIfMissing(repo, new Passage("మా చిన్న ఇల్లు", "Telugu", "ALL", "EASY", "మా ఇల్లు చాలా అందంగా ఉంటుంది.\n\nఇంటి ముందు చిన్న మొక్కలు ఉన్నాయి.\n\nప్రతి ఉదయం వాటికి నీళ్లు పోస్తాము.\n\nసాయంత్రం అందరం కలిసి ఆడుకుంటాము."));
            addIfMissing(repo, new Passage("పండ్ల బుట్ట", "Telugu", "ALL", "EASY", "అమ్మ ఒక బుట్టలో పండ్లు పెట్టింది.\n\nఅందులో అరటిపండ్లు, ఆపిల్లు ఉన్నాయి.\n\nనేను ఒక పండు తీసుకుని తిన్నాను.\n\nపండ్లు ఆరోగ్యానికి మంచివి."));
            addIfMissing(repo, new Passage("వానలో ఆట", "Telugu", "ALL", "EASY", "ఆకాశంలో నల్లని మేఘాలు వచ్చాయి.\n\nకొద్దిసేపటికి వాన మొదలైంది.\n\nపిల్లలు కిటికీ దగ్గర నిలబడి వానను చూశారు.\n\nవాన ఆగిన తర్వాత బయట చల్లని గాలి వీచింది."));
            addIfMissing(repo, new Passage("మన ఊరి చెరువు", "Telugu", "ALL", "MEDIUM", "మన ఊరి చెరువు చాలా మందికి ఉపయోగపడుతుంది.\n\nరైతులు పంటలకు నీటిని ఉపయోగిస్తారు.\n\nపక్షులు చెరువు దగ్గరికి వచ్చి నీరు తాగుతాయి.\n\nచెత్త వేయకుండా చెరువును శుభ్రంగా ఉంచడం మన బాధ్యత."));
            addIfMissing(repo, new Passage("పుస్తకాల ప్రపంచం", "Telugu", "ALL", "MEDIUM", "పుస్తకాలు మనకు ఎన్నో కొత్త విషయాలను పరిచయం చేస్తాయి.\n\nకథలు చదవడం వల్ల ఊహాశక్తి పెరుగుతుంది.\n\nవిజ్ఞాన పుస్తకాలు ప్రశ్నలు అడగడం నేర్పుతాయి.\n\nప్రతిరోజూ కొంత సమయం చదవడానికి కేటాయించడం మంచి అలవాటు."));
            addIfMissing(repo, new Passage("నీటిని ఆదా చేద్దాం", "Telugu", "ALL", "MEDIUM", "నీరు ప్రతి జీవికి అవసరమైన సహజ వనరు.\n\nకుళాయి తెరిచి వదిలేయకుండా వెంటనే మూసివేయాలి.\n\nవర్షపు నీటిని సేకరించి మొక్కలకు ఉపయోగించవచ్చు.\n\nచిన్న మార్పులు కూడా భవిష్యత్తులో నీటి కొరతను తగ్గిస్తాయి."));
            addIfMissing(repo, new Passage("సాంకేతికతలో బాధ్యత", "Telugu", "ALL", "HARD", "సాంకేతికత మన రోజువారీ జీవితంలో అనేక మార్పులను తీసుకొచ్చింది.\n\nసమాచారాన్ని వేగంగా పొందడం, దూరంలోని వ్యక్తులతో మాట్లాడడం సులభమైంది.\n\nఅయితే వ్యక్తిగత సమాచారాన్ని భద్రంగా ఉంచడం కూడా అంతే ముఖ్యం.\n\nసాంకేతిక సాధనాలను జాగ్రత్తగా, బాధ్యతతో ఉపయోగించినప్పుడే సమాజానికి మేలు జరుగుతుంది."));
            addIfMissing(repo, new Passage("పర్యావరణ సమతుల్యత", "Telugu", "ALL", "HARD", "ప్రకృతిలో ప్రతి జీవికి ఒక ప్రత్యేకమైన స్థానం ఉంటుంది.\n\nచెట్లు గాలిని శుభ్రపరుస్తాయి మరియు అనేక జీవులకు ఆశ్రయం కల్పిస్తాయి.\n\nఅడవులు తగ్గిపోతే వాతావరణం, నీటి వనరులు మరియు జీవవైవిధ్యం ప్రభావితమవుతాయి.\n\nప్రకృతి వనరులను సంరక్షించడం మనందరి ఉమ్మడి బాధ్యత."));
            addIfMissing(repo, new Passage("సమాచారాన్ని పరిశీలించడం", "Telugu", "ALL", "HARD", "ఇంటర్నెట్‌లో కనిపించే ప్రతి సమాచారం నిజమని నమ్మకూడదు.\n\nసమాచారం ఎక్కడి నుంచి వచ్చిందో ముందుగా తెలుసుకోవాలి.\n\nవిశ్వసనీయమైన ఆధారాలతో ఇతర నివేదికలను పోల్చి చూడాలి.\n\nఆలోచించి పంచుకునే అలవాటు తప్పుడు సమాచారాన్ని తగ్గించడంలో సహాయపడుతుంది."));
            addIfMissing(repo, new Passage("मेरा प्यारा घर", "Hindi", "ALL", "EASY", "मेरा घर साफ और सुंदर है।\n\nघर के सामने एक छोटा पेड़ है।\n\nहम रोज पौधों को पानी देते हैं।\n\nशाम को हम सब साथ बैठते हैं।"));
            addIfMissing(repo, new Passage("रंगीन पतंग", "Hindi", "ALL", "EASY", "मेरी पतंग लाल और पीली है।\n\nमैं उसे खुले मैदान में उड़ाता हूँ।\n\nहवा चलती है और पतंग ऊपर जाती है।\n\nमेरे दोस्त भी खुशी से ताली बजाते हैं।"));
            addIfMissing(repo, new Passage("सुबह का समय", "Hindi", "ALL", "EASY", "सुबह सूरज धीरे धीरे निकलता है।\n\nपक्षी पेड़ों पर मीठा गाते हैं।\n\nलोग बगीचे में टहलने जाते हैं।\n\nठंडी हवा सबको अच्छा महसूस कराती है।"));
            addIfMissing(repo, new Passage("हमारा पुस्तकालय", "Hindi", "ALL", "MEDIUM", "हमारे विद्यालय में एक बड़ा पुस्तकालय है।\n\nवहाँ कहानियों और विज्ञान की अनेक पुस्तकें हैं।\n\nविद्यार्थी अपनी पसंद की किताबें पढ़ते हैं।\n\nपढ़ने से ज्ञान बढ़ता है और नए विचार मिलते हैं।"));
            addIfMissing(repo, new Passage("पानी बचाने का प्रयास", "Hindi", "ALL", "MEDIUM", "पानी सभी जीवों के लिए आवश्यक है।\n\nहमें उपयोग के बाद नल अच्छी तरह बंद करना चाहिए।\n\nबारिश का पानी इकट्ठा करके पौधों में डाल सकते हैं।\n\nहर व्यक्ति की छोटी कोशिश पानी बचाने में मदद करती है।"));
            addIfMissing(repo, new Passage("मिलकर काम करना", "Hindi", "ALL", "MEDIUM", "हमारी कक्षा ने विद्यालय का बगीचा साफ करने का निर्णय लिया।\n\nकुछ बच्चों ने सूखे पत्ते इकट्ठा किए।\n\nदूसरे बच्चों ने पौधों को पानी दिया और क्यारियाँ ठीक कीं।\n\nमिलकर काम करने से कठिन काम भी आसान हो गया।"));
            addIfMissing(repo, new Passage("प्रकृति की विविधता", "Hindi", "ALL", "HARD", "प्रकृति में अनेक प्रकार के पेड़, पौधे और जीव पाए जाते हैं।\n\nहर प्रजाति पर्यावरण के संतुलन में महत्वपूर्ण भूमिका निभाती है।\n\nजब प्राकृतिक आवास नष्ट होते हैं, तो कई जीवों का जीवन संकट में पड़ जाता है।\n\nजैव विविधता की रक्षा करना आने वाली पीढ़ियों के लिए आवश्यक है।"));
            addIfMissing(repo, new Passage("डिजिटल दुनिया में सावधानी", "Hindi", "ALL", "HARD", "इंटरनेट पर जानकारी बहुत तेजी से फैलती है।\n\nलेकिन हर संदेश और समाचार सही हो, यह जरूरी नहीं है।\n\nकिसी बात को साझा करने से पहले उसका स्रोत और प्रमाण जाँचना चाहिए।\n\nजिम्मेदार उपयोगकर्ता सोच समझकर जानकारी साझा करते हैं।"));
            addIfMissing(repo, new Passage("स्वच्छ ऊर्जा का भविष्य", "Hindi", "ALL", "HARD", "सौर ऊर्जा और पवन ऊर्जा जैसे स्रोत प्रकृति से प्राप्त होते हैं।\n\nइनका उपयोग प्रदूषण कम करने में सहायता कर सकता है।\n\nइसके लिए सही योजना, तकनीकी व्यवस्था और ऊर्जा भंडारण जरूरी है।\n\nस्वच्छ ऊर्जा का विकास पर्यावरण और समाज दोनों के लिए लाभदायक हो सकता है।"));
            addIfMissing(repo, new Passage("میرا پیارا گھر", "Urdu", "ALL", "EASY", "میرا گھر صاف اور خوبصورت ہے۔\n\nگھر کے سامنے ایک چھوٹا درخت ہے۔\n\nہم روز پودوں کو پانی دیتے ہیں۔\n\nشام کو سب مل کر بیٹھتے ہیں۔"));
            addIfMissing(repo, new Passage("رنگین پتنگ", "Urdu", "ALL", "EASY", "میری پتنگ سرخ اور پیلی ہے۔\n\nمیں اسے کھلے میدان میں اڑاتا ہوں۔\n\nہوا چلتی ہے اور پتنگ اوپر جاتی ہے۔\n\nمیرے دوست خوشی سے تالیاں بجاتے ہیں۔"));
            addIfMissing(repo, new Passage("صبح کا وقت", "Urdu", "ALL", "EASY", "صبح سورج آہستہ آہستہ نکلتا ہے۔\n\nپرندے درختوں پر میٹھے گیت گاتے ہیں۔\n\nلوگ باغ میں سیر کرنے جاتے ہیں۔\n\nٹھنڈی ہوا سب کو اچھا محسوس کراتی ہے۔"));
            addIfMissing(repo, new Passage("ہماری لائبریری", "Urdu", "ALL", "MEDIUM", "ہمارے اسکول میں ایک بڑی لائبریری ہے۔\n\nوہاں کہانیوں اور سائنس کی بہت سی کتابیں ہیں۔\n\nطلبہ اپنی پسند کی کتابیں پڑھتے ہیں۔\n\nمطالعہ کرنے سے علم بڑھتا ہے اور نئے خیالات ملتے ہیں۔"));
            addIfMissing(repo, new Passage("پانی بچائیں", "Urdu", "ALL", "MEDIUM", "پانی تمام جانداروں کے لیے ضروری ہے۔\n\nاستعمال کے بعد نل اچھی طرح بند کرنا چاہیے۔\n\nبارش کا پانی جمع کرکے پودوں کو دیا جا سکتا ہے۔\n\nہر شخص کی چھوٹی کوشش پانی بچانے میں مدد دیتی ہے۔"));
            addIfMissing(repo, new Passage("مل جل کر کام", "Urdu", "ALL", "MEDIUM", "ہماری جماعت نے اسکول کے باغ کو صاف کرنے کا فیصلہ کیا۔\n\nکچھ بچوں نے خشک پتے جمع کیے۔\n\nدوسرے بچوں نے پودوں کو پانی دیا اور کیاریاں درست کیں۔\n\nمل جل کر کام کرنے سے مشکل کام بھی آسان ہو گیا۔"));
            addIfMissing(repo, new Passage("قدرتی تنوع", "Urdu", "ALL", "HARD", "قدرت میں کئی قسم کے درخت، پودے اور جانور پائے جاتے ہیں۔\n\nہر نوع ماحول کے توازن میں اہم کردار ادا کرتی ہے۔\n\nجب قدرتی رہائش گاہیں ختم ہوتی ہیں تو بہت سے جانوروں کی زندگی متاثر ہوتی ہے۔\n\nقدرتی تنوع کی حفاظت آنے والی نسلوں کے لیے ضروری ہے۔"));
            addIfMissing(repo, new Passage("انٹرنیٹ کا ذمہ دار استعمال", "Urdu", "ALL", "HARD", "انٹرنیٹ پر معلومات بہت تیزی سے پھیلتی ہیں۔\n\nلیکن ہر خبر اور پیغام درست نہیں ہوتا۔\n\nکسی بات کو آگے بھیجنے سے پہلے اس کا ذریعہ اور ثبوت جانچنا چاہیے۔\n\nذمہ دار صارف سوچ سمجھ کر معلومات دوسروں تک پہنچاتے ہیں۔"));
            addIfMissing(repo, new Passage("صاف توانائی", "Urdu", "ALL", "HARD", "شمسی توانائی اور ہوا سے حاصل ہونے والی توانائی قدرتی ذرائع ہیں۔\n\nان کا استعمال آلودگی کم کرنے میں مدد دے سکتا ہے۔\n\nاس کے لیے مناسب منصوبہ بندی اور توانائی محفوظ کرنے کے نظام ضروری ہیں۔\n\nصاف توانائی ماحول اور معاشرے دونوں کے لیے فائدہ مند ہے۔"));

        };
    }

    private void addIfMissing(PassageRepository repo, Passage passage) {
        boolean exists = repo.findAll().stream().anyMatch(p -> p.getTitle().equals(passage.getTitle()) && p.getLanguage().equals(passage.getLanguage()));
        if (!exists) repo.save(passage);
    }
}
