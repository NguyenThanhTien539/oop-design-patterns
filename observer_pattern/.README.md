### Observer Pattern (Java)

This example shows the Observer design pattern in Java. `VideoData` is the
subject that notifies multiple observers (email, phone, Facebook) whenever its
state changes.

#### Structure

- `Main.java`: demo runner
- `VideoData.java`: concrete subject
- `base/Subject.java`: base subject with attach/detach/notify
- `base/Observer.java`: base observer
- `notifiers/*Notifier.java`: concrete observers

#### How it works

- Observers register themselves with the subject in their constructors.
- When `VideoData` changes, it calls `notifyObservers(...)`.
- Each observer pulls the updated data from the subject and prints a message.

#### Build and run (PowerShell)

Run from the parent folder of `observer_pattern`:

```powershell
cd E:\WEB\DESIGN_PATTERN
javac -d out .\observer_pattern\*.java .\observer_pattern\base\*.java .\observer_pattern\notifiers\*.java
java -cp out observer_pattern.Main
```

#### Notes

- The `package` declaration is `observer_pattern`, so compile from its parent
	directory to keep the package path correct.
