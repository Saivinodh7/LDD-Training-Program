FILESEXTRAPATHS:prepend :="${THISDIR}/files/:"

SRC_URI:append = " file://world.c"

do_compile:append() {
    cd ${S}
    ${CC} ${CFLAGS} ${LDFLAGS} world.c -o world
}

do_install:append() {
    install -m 777 ${S}/world ${D}/usr/bin
}
