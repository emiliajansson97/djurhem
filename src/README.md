### Hur kör man programmet: Vilken fil man kör, och raderna som syns i Run-fönstret. Kopiera raderna från en ny körning.

  Man kör filen genom Main.java. Körning:
  Katthemmet öppnar!
  Vi hälsar Alfred välkommen!
  Alfred är en katt, Maine coon som väger 7.0 kg. Alfred äter kattmat
  Vi hälsar Boris välkommen!
  Boris är en hund, Bulldog som väger 12.0 kg. Boris äter hundmat
  Vi hälsar Nemo välkommen!
  Nemo är en fisk, clownfisk som väger 0.2 kg. Nemo äter flingor
  Vikten kan inte vara 0 eller mindre. Vikten har inte ändrats
  Boris är en hund, Bulldog som väger 12.0 kg. Boris äter hundmat
  vikten har ändrats
  Boris är en hund, Bulldog som väger 3.0 kg. Boris äter hundmat
  Djurhemmet stänger
  Antal djur 3
  Alfred
  Boris
  Nemo


### Felsökning: Ett fel eller problem du stötte på, till exempel ett rött fel i IntelliJ eller en rad som blev fel i utskriften, och hur du löste det.
Har inte haft några större felsökningsproblem. Ett fel jag gjorde var att när jag ändrade från int till double så hade jag missat det på ett ställe och koden gick inte att köra men det var enkelt att bara ändra även den till double. Hade mer problem med att lösa polymorfism med det löste sig med metoden skrivsin().

### Hjälpmedel: Vilka hjälpmedel du använde, till exempel AI, studieguiden eller klasskamrater, och vad som hjälpte dig mest. Använde du AI: skriv också vad du ändrade i förslaget.
Jag har mest använt mig av studieguiden, gått tillbaka till tidigare övningar och kollat, samt AI. AI använde jag mest för att förstå polymorfism. Använde också AI för att få tips vart jag skulle kunna sätta in en for-loop vilket AI tyckte att jag skulle göra en lista genom metoden skrivsin() men jag slutade med att göra en lista av namnen istället i slutet. Jag tyckte nog att det som var mest hjälpsamt var att gå tillbaka till gamla övningar där jag redan har förstått hur koden fungerade och sedan anpassa den till den här uppgiften.

### Ny sort: vilka rader du lade till i Main, och varför inget annat behövde ändras.
Nya rader i main: Fisk nemo = new Fisk("Nemo", 0.2, "fisk", "flingor", "clownfisk");
skrivsin(nemo);
Jag behövde inte ändra något annat eftersom metoden skrivsin() tar emot ett objekt av typen Djur. Eftersom Fisk ärver från Djur fungerar samma metod också för fisk.