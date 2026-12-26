# Desenvolver o Stride

O pacote do app é `app.stride`. O código fica em `app/src/main/java/de/tadris/fitness`, o mesmo caminho usado no FitoTrack.

## Compilar

O GitHub Actions compila a cada push (`.github/workflows/build.yml`). Para compilar na sua máquina, use JDK 21:

```bash
./gradlew assembleDebug
```

Os testes rodam com `./gradlew testDebugUnitTest`.

## APKs de teste

Cada push gera um APK de debug. O do `main` vai para a pré-release [dev](../../../releases/tag/dev), e o dos outros branches vai para a pré-release `teste`. Nenhum dos dois é uma versão estável.

## Publicar uma versão

1. Aumente `versionCode` e `versionName` em `app/build.gradle`.
2. Escreva as novidades em `.github/release-notes.md`.
3. Crie uma tag com `v` na frente, como `v1.0.6`. O workflow `release.yml` compila, assina e publica o APK.

A assinatura usa os segredos `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` e `KEY_PASSWORD` do repositório.

## Arquivos que não podem mudar de lugar

O app abre `doc/politica-de-privacidade.md` (em português) ou `doc/privacy-policy.md` (nos outros idiomas), `doc/stride-e-strava.md` e `NOTICE.md` direto do GitHub. Versões antigas do app abrem sempre `doc/privacy-policy.md`. Se um deles mudar de pasta, o link quebra para quem já instalou.
