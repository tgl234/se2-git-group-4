# SE II – Git-Übung

Dieses Repository enthält keinen Programmcode – nur kleine Textdateien.
Ihr übt den Git-Ablauf: Branch, Commit, Push, Pull Request, Konflikt.

Regel: Niemals direkt auf main pushen – immer einen Pull Request verwenden.

## Was wir gelernt haben (Gruppe 4 – TSG Snapshot Squad)

- **Erst speichern, dann `git add`.** Zweimal war die Datei in VS Code noch nicht gespeichert – der Commit war leer („no changes added to commit“). Seitdem: Strg+S, dann `git diff` prüfen.
- **Vor jedem neuen Branch `git switch main` und `git pull`.** Einige Branches wurden von einem alten Stand abgezweigt. Beim Mergen wurden dadurch Dateien anderer Mitglieder gelöscht; wir haben sie per Pull Request wiederhergestellt.
- **Konflikte vollständig lösen.** Einmal gingen die Markierungen `<<<<<<<`, `=======`, `>>>>>>>` mit in den Commit, zweimal ging beim Konfliktlösen der Teamname verloren. Lösung: vor dem Commit `git diff` und die Datei auf GitHub prüfen.
- **Nie direkt auf `main`.** Ein Branch wurde einmal lokal gemergt und direkt gepusht statt über einen Pull Request. Danach lief alles über Pull Request und Review.
- **`git diff` öffnet eine Anzeige:** mit `q` beenden, sonst warten die nächsten Befehle.

Den Verlauf haben wir bewusst nicht umgeschrieben: Er zeigt, welche Fehler passiert sind und wie wir sie behoben haben.
