DESCRIPTION = "Hello Library Example"
LICENSE = "CLOSED"

SRC_URI = "file://main.c \
           file://hello.c \
           file://hello.h \
           file://Makefile"

S = "${WORKDIR}"

do_compile() {
    cd ${S}
    make
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 hello ${D}${bindir}/hellolib
}
