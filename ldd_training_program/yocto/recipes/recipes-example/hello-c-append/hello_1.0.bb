DESCRIPTIOM="recipe for hello c example"
LICENSE="CLOSED"

SRC_URI="file://hello.c"

S="${WORKDIR}"

do_compile(){
    ${CC} ${LDFLAGS} hello.c -o hello
}
do_install(){
    install -d ${D}/usr/bin
    install -m 777 ${S}/hello ${D}/usr/bin/hello
}
