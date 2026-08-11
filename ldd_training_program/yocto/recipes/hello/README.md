# Hello World BitBake Recipe

A typical recipe structure:

```text
hello/
  hello_1.0.bb
  files/
    hello.c
```

Typical recipe concepts:

```bitbake
SUMMARY = "Hello application"
LICENSE = "CLOSED"
SRC_URI = "file://hello.c"

do_compile() {
    ${CC} ${CFLAGS} ${LDFLAGS} hello.c -o hello
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 hello ${D}${bindir}/hello
}
```

Build:

```bash
bitbake hello
```

Test the installed application on the target:

```bash
which hello
hello
```
