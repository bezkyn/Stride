# Por que os números do Stride e do Strava são diferentes?

Você gravou a mesma caminhada nos dois apps e cada um mostrou um número. Isso é normal, e quase sempre não tem nada de errado com o seu celular.

Os dois apps recebem do GPS uma sequência de pontos com alguma margem de erro. Cada um limpa esses pontos e faz as contas do seu jeito. Por isso o resultado muda um pouco, e na subida pode mudar bastante.

## Subida (elevação)

É onde a diferença mais aparece. O GPS é bom para dizer em que rua você está, mas ruim para dizer a que altura. Mesmo com você parado, a altitude pode variar vários metros.

O que muda entre os apps é de onde vem a altitude:

- **Celular com barômetro:** esse sensor mede a pressão do ar, que cai conforme você sobe. O Stride usa essa medida, bem mais estável que a do GPS.
- **Celular sem barômetro:** o Stride usa a altitude do GPS. O Strava usa o seu percurso para consultar um mapa de altitudes próprio.

Para a oscilação do sinal não virar subida, o Stride ignora as variações pequenas. Com barômetro, a subida só conta a partir de 2 metros. Sem barômetro, a partir de 10 metros. O Strava [informa usar os mesmos limites](https://support.strava.com/hc/en-us/articles/115001294564-Elevation-on-Strava-FAQs).

Na prática, sem barômetro:

- uma ladeira curta, de 6 ou 8 metros, pode não aparecer na subida;
- um erro maior do GPS pode aparecer como uma subida que não existiu.

Nesse caso, o número do Strava costuma estar mais perto da realidade, porque o mapa dele não depende da altitude do seu GPS.

**Meu celular tem barômetro?** No Stride, abra **Perfil → Sobre o Stride → Opções avançadas → Debug do sensor de pressão**. Se aparecer um valor perto de 1000 hPa (em lugares altos, um pouco menos), tem. Se ficar em −1,00, não tem.

## Distância

O Stride soma os trechos entre os pontos do GPS. Antes, joga fora os pontos imprecisos (com erro acima de 25 metros) e os saltos impossíveis, como andar 200 metros em 2 segundos.

O Strava faz a limpeza dele, com outras regras. Prédios altos, árvores fechadas e túneis atrapalham o sinal e aumentam a diferença.

## Tempo e ritmo

O ritmo é o tempo dividido pela distância. Se um desses dois muda, o ritmo muda junto.

A pausa automática também pesa. No Stride, ela entra quando você fica cerca de 10 segundos sem sair do lugar. Se o outro app pausar antes ou depois, o tempo em movimento não vai bater. Dá para desligar a pausa automática em **Perfil → Gravação**.

## Calorias

Nenhum app mede calorias de verdade pelo celular: todos estimam. O Stride usa o tipo de atividade, o tempo, a velocidade, a subida e o seu peso. Se você preencher idade, altura e sexo, eles também entram na conta.

Confira se o peso é o mesmo nos dois apps. Um peso desatualizado já muda bastante o resultado.

## Como deixar os números mais próximos

1. Antes de começar, espere o GPS encontrar sinal, de preferência em lugar aberto.
2. Comece e termine a gravação na mesma hora nos dois apps.
3. Deixe a pausa automática igual nos dois: ligada ou desligada.
4. Preencha o seu peso certo nos dois.
5. Mantenha o Stride atualizado. O limite de 10 metros para celular sem barômetro chegou na versão 1.0.5.

## Em qual número eu confio?

Para acompanhar a sua evolução, escolha um app e compare os treinos dentro dele. Como a conta é sempre a mesma, dá para ver se você está melhorando. Comparar um treino do Strava com outro do Stride mistura duas contas diferentes.

## Achou uma diferença grande demais?

Abra uma [issue no GitHub](https://github.com/bezkyn/Stride/issues) com a versão do Stride, o modelo do celular e um print da atividade em cada app. Se o mapa aparecer no print, cubra o começo e o fim do percurso para não mostrar onde você mora.

---

O Stride é um projeto independente, sem ligação com o Strava.
