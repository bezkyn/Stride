Correções de contraste, acabamento visual do tema Vidro e padronização de componentes.

### Melhorias visuais
- **Contraste no tema Claro e em textos secundários:** as zonas de frequência cardíaca agora usam as cores adaptativas do tema (antes ficavam quase ilegíveis no branco), o interruptor (`PassadaSwitch`) desligado ganhou contraste claro e os tons `faint`, `energy` e `altitude` atingiram contraste AA
- **Cantos arredondados em `SkewShape`:** o parâmetro `corner` passou a ser desenhado corretamente nos 29 usos (botão de pausa, barras, medalhas e tags)
- **Tipografia sem corte vertical:** corrigido `lineHeight` em títulos e números escalados (`PassadaTopBar`, `StrideTopAppBar`, `ShowWorkoutScreen`, `WorkoutListItem` e `HistoryScreen`)
- **Tema Vidro mais limpo:** aplicado `glassScrollEdges` no Perfil, Aparência, Sobre e Estatísticas; superfícies `surfaceContainer*`/`surfaceVariant` trocadas por tokens translúcidos do tema; removida a faixa escura artificial em atividades sem rota
- **Prévia de tema corrigida:** o preview do Vidro agora usa o mesmo `glassBackdrop()` proporcional com a mancha azul, e os rótulos não quebram mais em telas estreitas
- **Componentes unificados:** `ShowWorkoutScreen`, `ShareWorkoutScreen` e `WorkoutMapScreen` agora usam `StrideTopAppBar` (alinhada com `PassadaTopBar`); seta de voltar de `EditWorkoutStartEndScreen` diferenciada da ação de cortar início; interruptores, raios de botão (`14dp`), chevron (`ph_caret_right`), marca coral de `SectionTitle` e títulos de `AlertDialog` em caixa alta padronizados
- **Splash clara e escura:** adicionada variante clara da splash (`values/splashscreen.xml`) mantendo a escura em `values-night/splashscreen.xml`, e fundos XML legados alinhados com `passada_ice`/`passada_ink`

### Correções
- Datas mensais no Histórico e em Estatísticas respeitam o idioma do aparelho em vez de fixar `"de"`
- Prefixo da semana em Estatísticas adapta conforme o idioma (`S`/`W`)
- Energia em `ThisWeekCard` e `WorkoutListItem` respeita a unidade escolhida (`kcal`/`kJ`)
- Cor azul-marinho legada do FitoTrack em `ShareWorkoutScreen` substituída por `Brand.Ink`

### Atualização
Quem está na 1.0.3 ou mais nova recebe esta versão pelo próprio app (Sobre → Atualizações). Para instalar à mão, baixe o `stride-1.0.7.apk` abaixo; ele atualiza as versões anteriores sem perder dados. Se quiser, confira o arquivo pelo `.sha256`.
