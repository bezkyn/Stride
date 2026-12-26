# Política de privacidade do Stride

*Última atualização: dezembro de 2026* · [English version](privacy-policy.md)

O Stride é um app de exercícios de código aberto, mantido por [bezkyn](https://github.com/bezkyn). Ele foi feito para funcionar no seu celular, sem conta, sem anúncios e sem rastreamento. Esta página explica, sem rodeio, o que o app guarda, onde guarda e quando algo sai do seu aparelho.

## Resumo

- Não existe conta nem servidor do Stride. Eu não recebo nenhum dado seu.
- Tudo o que o app registra fica no seu celular.
- Nada é enviado para ninguém sem você ligar a opção antes.
- Não há anúncios, analytics nem rastreadores de terceiros.

## O que fica guardado no seu celular

- **Treinos:** pontos de GPS, distância, tempo, ritmo, subida, frequência cardíaca (se você usar um sensor) e as anotações que você fizer.
- **Perfil:** nome, foto, peso, altura, idade e tamanho do passo, se você preencher. Servem para calcular calorias, passos e zonas de frequência cardíaca.
- **Passos do dia:** quando o contador de passos está ligado, o app guarda a contagem que o próprio celular fornece.
- **Configurações, metas, tênis, rotas favoritas e treinos intervalados.**

Esses dados ficam só no armazenamento do app. O histórico de treinos **não** vai para o backup automático na nuvem do Google.

## Permissões e para que servem

- **Localização (inclusive em segundo plano):** gravar o percurso enquanto você treina, mesmo com a tela desligada. O app só usa o GPS durante uma gravação.
- **Atividade física:** contar passos com o sensor do celular.
- **Bluetooth:** conectar a um sensor de frequência cardíaca, se você tiver um.
- **Notificações:** mostrar o treino em andamento, lembretes e avisos de atualização.
- **Internet:** carregar o mapa e as outras funções da seção seguinte. Nenhuma delas envia seus treinos sem você pedir.
- **Instalar apps:** para instalar as atualizações do próprio Stride, baixadas do GitHub.

## Quando algo sai do seu celular

O Stride só se conecta à internet nestes casos:

- **Mapa:** os pedaços do mapa vêm do OpenStreetMap (ou do Humanitarian OSM, se você escolher esse estilo). Como em qualquer site, o servidor do mapa vê o seu endereço IP e a região que está sendo carregada. Veja a [política de privacidade da OpenStreetMap Foundation](https://wiki.osmfoundation.org/wiki/Privacy_Policy). Com os mapas offline ligados, o mapa é lido do arquivo baixado e não há essa conexão.
- **Download de mapas offline:** quando você baixa uma região, o arquivo vem de um espelho público do projeto Mapsforge.
- **Atualizações:** com a opção "Atualizar automaticamente" ligada, que já vem ligada, o app consulta o GitHub algumas vezes por dia para ver se há versão nova. O GitHub vê o seu IP e a versão do app. Dá para desligar em Sobre → Atualizações.
- **Envio ao OpenStreetMap:** se você decidir enviar um treino como trilha GPS para melhorar o mapa, o percurso vai para a OpenStreetMap Foundation, na sua conta. Você escolhe a visibilidade (por exemplo, "privado") e pode cortar o começo e o fim do trajeto para não mostrar onde mora.
- **Health Connect:** se você ligar a integração, o app grava os treinos no Health Connect do Android: tipo de exercício, distância, calorias e passos. A partir daí, esses dados seguem as regras do Health Connect e dos apps a que você der acesso.
- **Exportação automática:** se você configurar, o app salva os treinos numa pasta que você escolher ou envia para um endereço de servidor que você informar. O destino é seu, e o app avisa quando o endereço não é seguro (sem HTTPS).
- **Compartilhar:** imagens, figurinhas e arquivos GPX só saem quando você toca em compartilhar e escolhe o app de destino.

## Backup e exclusão

- **Backup:** em Perfil → Backup você gera um arquivo com seus dados e escolhe onde guardar. Esse arquivo fica sob o seu controle.
- **Apagar:** você pode excluir treinos um a um no app. Para apagar tudo, limpe os dados do Stride nas configurações do Android ou desinstale o app. Como não há servidor, não existe nada guardado do meu lado para pedir exclusão.

## Crianças

O Stride não pede idade para usar e não coleta dados de ninguém. A idade no perfil é opcional e serve só para calcular as zonas de frequência cardíaca.

## Mudanças nesta política

Se o app passar a usar algum dado de outro jeito, esta página será atualizada antes, e a mudança aparece nas notas da versão.

## Transparência e contato

O [código do Stride](https://github.com/bezkyn/Stride) é aberto: qualquer pessoa pode conferir se o que está escrito aqui é verdade. Dúvidas ou problemas? Abra uma [issue no GitHub](https://github.com/bezkyn/Stride/issues).

O Stride é derivado do [FitoTrack](https://codeberg.org/jannis/FitoTrack) e mantém o mesmo modelo de privacidade.
