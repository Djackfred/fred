# METARECALL CLOUD FACTORY — mode gratuit strict

## Règle budgétaire
Budget autorisé : 0 €. Aucun abonnement, aucune ressource payante, aucun dépassement volontaire.

## Architecture gratuite retenue
- GitHub Free : dépôt du code et historique des versions.
- GitHub Actions : vérifications automatiques sur runners hébergés, dans le quota gratuit du compte.
- Render Static Site existant : hébergement du prototype web, sous réserve des limites de son offre gratuite actuelle.
- Supabase existant : authentification et données du prototype, sous réserve des quotas gratuits du projet.
- GitHub Codespaces : environnement de développement cloud ponctuel, dans le quota individuel gratuit (quota et disponibilité à contrôler avant chaque session).

## Limites importantes
- Les quotas gratuits ne sont pas une machine virtuelle permanente.
- Codespaces est facturé au-delà du quota inclus : ne jamais augmenter le budget de dépense.
- GitHub Actions est limité par les quotas du compte ; surveiller l'utilisation et garder une limite de dépense à 0 dans les paramètres de facturation.
- Aucun GPU gratuit permanent n'est garanti. Le développement Unreal Engine complet et le rendu 3D lourd ne sont donc pas inclus dans cette première usine cloud.
- Les runners CI vérifient le code ; ils ne remplacent pas un test visuel réel dans un navigateur ou sur téléphone.
- Ne jamais stocker de mot de passe, clé privée ou secret serveur dans le dépôt.

## Pipeline installé
À chaque push sur `metarecall-battle-arena`, GitHub Actions lance un contrôle léger du prototype. Le déploiement du site reste assuré par l'auto-déploiement Render déjà configuré.

## Contrôle financier
Avant d'activer une nouvelle ressource cloud, vérifier explicitement son tarif, son quota gratuit, la région et les conditions de réclamation/suspension. Si une carte bancaire ou une option payante est requise et que le risque de facturation ne peut pas être bloqué, ne pas l'activer.
