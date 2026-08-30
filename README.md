# ArchFlow

## Sobre o projeto

ArchFlow é um aplicativo Android desenvolvido para apresentar de forma visual e editorial a evolução de diferentes estilos arquitetônicos ao longo da história. O projeto combina um fluxo completo de autenticação de usuários com uma galeria informativa e minimalista.

O aplicativo aborda quatro estilos fundamentais: Gótico, Clássico, Brutalista e Contemporâneo. Toda a interface foi integralmente construída utilizando **Jetpack Compose**, seguindo princípios de design moderno, reatividade e separação clara de responsabilidades.

## Funcionalidades

- Cadastro de usuário com Firebase Authentication.
- Login por e-mail e senha.
- Persistência de sessão autenticada.
- Logout.
- Home com galeria visual dos quatro estilos.
- Navegação para detalhes de cada estilo.
- Características arquitetônicas detalhadas.
- Obras de referência por período.
- Fotografias locais das obras.
- Tratamento seguro de rota ou estilo inexistente.
- Interface responsiva com suporte integral a scroll.

## Tema: Evolução Arquitetônica

O projeto explora a transformação dos espaços construídos através de quatro pilares:

- **Gótico**: Foco em verticalidade, luz e monumentalidade.
- **Clássico**: Baseado em proporção, ordem e simetria.
- **Brutalista**: Expressão através da estrutura, materialidade e uso do concreto.
- **Contemporâneo**: Exploração de tecnologia, liberdade formal e novas linguagens.

Cada estilo possui uma seção dedicada com introdução histórica, lista de características principais, obras de referência icônicas e fotografias.

## Tecnologias utilizadas

- **Kotlin**: Linguagem principal do projeto.
- **Android SDK**: API Level 37 (compile/target) e minSdk 26.
- **Jetpack Compose**: Construção de interface declarativa.
- **Material 3**: Sistema de design e componentes.
- **Navigation Compose**: Gerenciamento de rotas e back stack (v2.10.0).
- **Firebase Authentication**: Gestão de identidade e segurança (BOM v34.10.0).
- **StateFlow**: Gerenciamento de estado reativo na camada de visualização.
- **Gradle Kotlin DSL**: Configuração de build moderna.
- **JUnit & Compose UI Test**: Infraestrutura de testes automatizados.

## Estrutura do aplicativo

O projeto está organizado nos seguintes pacotes principais dentro de `com.example.archflow`:

```
├── auth/
│   ├── AuthState.kt       # Definição dos estados de autenticação
│   └── AuthViewModel.kt   # Lógica de negócio e integração Firebase
├── navigation/
│   ├── AppRoute.kt        # Definição das rotas do aplicativo
│   └── AppNavigation.kt   # Grafo de navegação e NavHost
├── ui/
│   ├── login/             # Tela de login definitiva
│   ├── signup/            # Tela de cadastro definitiva
│   ├── home/              # Galeria editorial de estilos
│   ├── detail/            # Detalhes e galeria de obras
│   └── theme/             # Configurações de tema, cores e tipografia
└── MainActivity.kt        # Ponto de entrada e configuração do edge-to-edge
```

- **auth**: Responsável pelo estado da sessão e operações com o Firebase.
- **navigation**: Centraliza as rotas e o controle do fluxo de telas.
- **ui**: Contém as telas construídas inteiramente em Compose.

## Firebase Authentication

O projeto utiliza o Firebase para gerenciar o acesso seguro dos usuários através de e-mail e senha.

**Fluxo de Autenticação:**
1. **Cadastro**: Novo usuário registra-se -> Firebase valida e cria a conta -> Estado muda para `Authenticated` -> Redirecionamento automático para Home.
2. **Login**: Usuário existente informa credenciais -> Firebase autentica -> Acesso à área restrita (Home).
3. **Logout**: Sessão encerrada -> Estado volta para `Unauthenticated` -> Redirecionamento seguro para a tela de Login, limpando o histórico de navegação.

## Como executar

1. Clone o repositório para sua máquina local.
2. Abra o projeto no **Android Studio** (versão Ladybug ou superior recomendada).
3. Aguarde a conclusão do **Gradle Sync**.
4. Configure um emulador ou conecte um dispositivo Android físico com API 26 ou superior.
5. Execute o módulo `app`.

O projeto já contém a configuração necessária do Firebase (`google-services.json`) integrada ao módulo principal para possibilitar os testes de autenticação.

## Testes e validação

O ArchFlow possui uma suíte de **27 testes instrumentados de UI** que cobrem os principais fluxos do sistema:

- **Autenticação**: Validação de foco, ações de teclado (Next/Done), confirmação de senhas divergentes e disparos de callbacks.
- **Navegação**: Transições entre telas, persistência de dados via rota (styleId) e tratamento de IDs inexistentes.
- **Conteúdo**: Verificação da renderização correta de títulos, textos editoriais e descrições dos quatro estilos.
- **Galeria**: Validação da presença de fotografias e suas descrições de acessibilidade.
- **Sessão**: Funcionamento do logout e proteção de rotas.

A auditoria de QA final confirmou a integridade do build (`assembleDebug`), ausência de erros de lint e pleno funcionamento da identidade visual.

## Créditos das imagens

| Arquivo no projeto | Obra | Autor | Licença | Fonte |
| --- | --- | --- | --- | --- |
| gothic_notre_dame.jpg | Catedral de Notre-Dame | Gerda Arendt | CC0 1.0 | [Wikimedia Commons — File:Notre-Dame de Paris, facade.jpg](https://commons.wikimedia.org/wiki/File:Notre-Dame_de_Paris,_facade.jpg) |
| gothic_cologne.jpg | Catedral de Colônia | Zeynepunuvar | CC BY 4.0 | [Wikimedia Commons — File:Cathedral of Cologne.jpg](https://commons.wikimedia.org/wiki/File:Cathedral_of_Cologne.jpg) |
| classical_parthenon.jpg | Partenon | TorbeyCharbel | CC BY 4.0 | [Wikimedia Commons — File:The Parthenon, Acropolis hill, Athens, Greece.jpg](https://commons.wikimedia.org/wiki/File:The_Parthenon,_Acropolis_hill,_Athens,_Greece.jpg) |
| classical_pantheon.jpg | Panteão | Meshari Alawfi | CC BY 4.0 | [Wikimedia Commons — File:PantheonRome.jpg](https://commons.wikimedia.org/wiki/File:PantheonRome.jpg) |
| brutalist_barbican.jpg | Barbican Estate | Matt Brown | CC BY 4.0 | [Wikimedia Commons — File:Barbican Estate 2026-07-08.jpg](https://commons.wikimedia.org/wiki/File:Barbican_Estate_2026-07-08.jpg) |
| brutalist_habitat67.jpg | Habitat 67 | Shawn M. Kent | CC BY-SA 4.0 | [Wikimedia Commons — File:Habitat 67 Montreal, QC.jpg](https://commons.wikimedia.org/wiki/File:Habitat_67_Montreal,_QC.jpg) |
| contemporary_heydar.jpg | Heydar Aliyev Center | lumoplank | CC0 1.0 | [Wikimedia Commons — File:Heydar Aliyev Center, Baku - HyderAliyevCenter8319.jpg](https://commons.wikimedia.org/wiki/File:Heydar_Aliyev_Center,_Baku_-_HyderAliyevCenter8319.jpg) |
| contemporary_shard.jpg | The Shard | Apoorv Karlekar | CC BY-SA 4.0 | [Wikimedia Commons — File:The SHard.jpg](https://commons.wikimedia.org/wiki/File:The_SHard.jpg) |

As imagens utilizadas pertencem aos respectivos autores e são reproduzidas conforme as licenças indicadas acima.

## Contexto acadêmico

Projeto desenvolvido como atividade da disciplina de **Programação de Aplicativos Mobile (PAM)**. O objetivo principal é a aplicação prática de conhecimentos em desenvolvimento nativo Android, arquitetura reativa com Jetpack Compose, integração com serviços em nuvem (Firebase) e criação de experiências de usuário consistentes e responsivas.
