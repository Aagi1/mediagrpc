# gRPC Media Client – Media Server 🎧 

Ce projet implémente une architecture **client–serveur** basée sur **gRPC** pour l’échange et le streaming de contenus multimédias. Il met en œuvre un **Media Server** capable de fournir des ressources média et un **Media Client** qui consomme ces services à distance via des appels gRPC.

## Objectif du projet

L’objectif principal de ce projet est de :
- comprendre le fonctionnement de **gRPC** et des **Protocol Buffers**,
- mettre en place une communication efficace entre un client et un serveur,
- gérer le transfert ou le streaming de médias dans une architecture distribuée.

Ce projet a une vocation pédagogique et expérimentale.


- Le **Media Server** expose des services gRPC (streaming ou requêtes simples).
- Le **Media Client** invoque ces services pour récupérer ou consommer des contenus multimédias.
- Les messages et services sont définis dans un fichier `.proto`.


## 🧠 Technologies utilisées

- **gRPC**
- **Protocol Buffers**
- **[Langage utilisé : Python / Java / Go / C++]**
- **Streaming RPC / Unary RPC** (selon l’implémentation)
