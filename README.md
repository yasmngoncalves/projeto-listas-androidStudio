# 📝 Lista de Tarefas - Android App

Um aplicativo simples e intuitivo para gerenciar suas tarefas diárias, desenvolvido em Kotlin para Android.

## 📱 Sobre o Projeto

Este é um aplicativo de lista de tarefas desenvolvido como atividade acadêmica para a disciplina de Desenvolvimento de Sistemas. O app permite aos usuários criar, editar, marcar como concluída e remover tarefas de forma simples e eficiente.

## ✨ Funcionalidades

- ✅ **Adicionar tarefas**: Crie novas tarefas com título e descrição
- ✏️ **Editar tarefas**: Modifique o título e descrição de tarefas existentes
- ☑️ **Marcar como concluída**: Use o checkbox para marcar tarefas como finalizadas
- 🗑️ **Remover tarefas**: Exclua tarefas que não são mais necessárias
- 📋 **Visualização em lista**: Interface limpa e organizada com RecyclerView
- 🎨 **Design moderno**: Interface seguindo as diretrizes do Material Design

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Kotlin
- **IDE**: Android Studio
- **SDK mínimo**: Android 7.0 (API 24)
- **SDK alvo**: Android 14 (API 34)
- **Bibliotecas**:
  - AndroidX Core KTX
  - Material Design Components
  - RecyclerView
  - ConstraintLayout
  - ViewBinding

## 📋 Pré-requisitos

- Android Studio Arctic Fox ou superior
- JDK 8 ou superior
- Android SDK 24 ou superior
- Dispositivo Android ou emulador

## 🚀 Como executar o projeto

1. **Clone o repositório**:
   ```bash
   git clone [URL_DO_SEU_REPOSITORIO]
   cd app-todo
   ```

2. **Abra o projeto no Android Studio**:
   - Abra o Android Studio
   - Selecione "Open an existing project"
   - Navegue até a pasta do projeto e selecione-a

3. **Sincronize o projeto**:
   - O Android Studio irá automaticamente sincronizar as dependências
   - Aguarde o processo de build finalizar

4. **Execute o aplicativo**:
   - Conecte um dispositivo Android ou inicie um emulador
   - Clique no botão "Run" (▶️) ou pressione Shift + F10

## 📱 Como usar o aplicativo

1. **Adicionar uma tarefa**:
   - Toque no botão flutuante (+) no canto inferior direito
   - Preencha o título (obrigatório) e a descrição (opcional)
   - Toque em "Adicionar"

2. **Marcar tarefa como concluída**:
   - Toque no checkbox ao lado da tarefa
   - A tarefa ficará com texto riscado quando concluída

3. **Editar uma tarefa**:
   - Toque na tarefa que deseja editar
   - Modifique o título e/ou descrição
   - Toque em "Salvar"

4. **Remover uma tarefa**:
   - Mantenha pressionado na tarefa que deseja remover
   - Confirme a remoção no diálogo que aparecer

## 📁 Estrutura do Projeto

```
app-todo/
├── app/
│   ├── src/main/
│   │   ├── java/com/exemplo/listadetarefas/
│   │   │   ├── MainActivity.kt          # Atividade principal
│   │   │   ├── Tarefa.kt               # Modelo de dados
│   │   │   └── TarefaAdapter.kt        # Adapter do RecyclerView
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml           # Layout principal
│   │   │   │   ├── item_tarefa.xml            # Layout do item da lista
│   │   │   │   └── dialog_adicionar_tarefa.xml # Layout do diálogo
│   │   │   ├── values/
│   │   │   │   ├── colors.xml          # Cores do app
│   │   │   │   ├── strings.xml         # Strings do app
│   │   │   │   └── themes.xml          # Temas do app
│   │   │   └── xml/
│   │   └── AndroidManifest.xml         # Manifesto da aplicação
│   └── build.gradle                    # Configurações do módulo
├── build.gradle                        # Configurações do projeto
├── settings.gradle                     # Configurações do Gradle
└── README.md                          # Este arquivo
```

## 🎯 Objetivos de Aprendizado

Este projeto foi desenvolvido para praticar:

- Desenvolvimento Android com Kotlin
- Uso de RecyclerView e Adapters
- Implementação de Material Design
- Gerenciamento de estado da aplicação
- Interação com o usuário através de diálogos
- Boas práticas de desenvolvimento Android

## 👨‍💻 Autor

Desenvolvido como atividade acadêmica para a disciplina de Desenvolvimento de Sistemas.

## 📄 Licença

Este projeto é desenvolvido para fins educacionais.

---

**Data de entrega**: 10 de setembro de 2025 às 23:59