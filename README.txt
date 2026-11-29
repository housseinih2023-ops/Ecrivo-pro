ÉCRIVO — paquet source de mise à jour

Cette version conserve l'éditeur et ses fonctions existantes. Elle intègre maintenant le nouvel accueil mobile Écrivo (Accueil, Documents, Modèles et Écrire), connecté aux documents enregistrés et aux modèles déjà présents. Elle conserve le design modernisé de l'éditeur et utilise Unity Ads comme unique solution publicitaire.

Unity Ads Android Game ID : 800451714
Rewarded placement : BP_Rewarded_Android
Test mode : ACTIVÉ

IMPORTANT : ce paquet contient le code source, pas un APK déjà compilé. Le workflow GitHub Actions construit l'APK lorsque les fichiers sont placés à la racine de la branche ecrivo-unity-ads du dépôt.

Vérifications effectuées : JavaScript contrôlé avec node --check ; aucune référence AdMob restante dans index.html ; le nouvel accueil est présent et relié aux fonctions existantes de documents et de modèles.

À tester ensuite : compilation Android réelle, affichage du nouvel accueil sur le téléphone, enregistrement TXT/PDF/Word, import de fichiers et Unity Ads sur appareil. Les annonces restent en mode test. Le workflow ne se déclenche que sur ecrivo-unity-ads, jamais sur main.
