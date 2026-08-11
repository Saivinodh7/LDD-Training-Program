# Linux Process Management

## Process creation

Typical relationship:

```text
Parent
  |
  +-- fork()
       |
       +-- Child
```

Useful commands:

```bash
ps aux
ps -ef
top
pstree
pgrep <name>
```

System calls to study:

```text
fork()
exec()
wait()
waitpid()
exit()
getpid()
getppid()
```

## Learning sequence

```text
fork()
  |
  +--> parent
  |
  +--> child
         |
         v
       exec()
         |
         v
     new program
```
