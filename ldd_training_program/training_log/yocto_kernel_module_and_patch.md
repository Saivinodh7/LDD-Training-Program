# Task 06 - Yocto Kernel Module and Patch Integration

## A. Standalone module first

The training flow was:

```text
Write driver
   |
   v
Build module manually
   |
   v
Copy .ko to target
   |
   v
insmod / rmmod
   |
   v
Validate probe
   |
   v
Create Yocto recipe
```

This separates driver-code problems from BitBake packaging problems.

## B. Yocto kernel-module recipe

A kernel module recipe should normally use the Yocto kernel module class:

```bitbake
SUMMARY = "Example external kernel module"
LICENSE = "CLOSED"

inherit module

SRC_URI = "file://hello_driver.c \
           file://Makefile"

S = "${WORKDIR}"

do_install() {
    install -d ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra
    install -m 0644 ${S}/hello_driver.ko \
        ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/
}
```

The exact packaging/install method should follow the active Yocto release and
kernel-module class conventions.

Useful commands:

```bash
bitbake <recipe>
bitbake -c compile <recipe>
bitbake -c install <recipe>
bitbake -e <recipe> | less
```

## C. Package dependency problem

A failure such as:

```text
depends on kernel-module-hello-driver-...
but it is not installable
```

usually means the module package was not generated as expected, the recipe
did not produce the expected package name, or the image/package configuration
does not include the correct package.

Inspect:

```bash
bitbake -e <recipe> | grep '^PACKAGES='
bitbake -e <recipe> | grep -E 'KERNEL_VERSION|MODULES'
```

Also inspect the recipe's `do_compile` and `do_install` logs.

## D. Kernel patch integration

The training environment used a custom BSP layer containing a kernel patch,
with an example patch name:

```text
0001-imx6ul-Add-MYS-6ULX-board-support.patch
```

Verify application with:

```bash
bitbake -e virtual/kernel | grep 0001-
```

The patch should be visible in the kernel recipe's source/patch variables.

## E. Patch troubleshooting

If the patch does not apply:

```bash
bitbake -c clean virtual/kernel
bitbake -c patch virtual/kernel
```

Then inspect:

```text
tmp/work/.../linux-*/temp/log.do_patch
```

If the layer is incompatible with the active Yocto release, BitBake may report
a message similar to:

```text
Layer ... is not compatible with the core layer
```

Fix the layer branch/compatibility metadata before debugging the patch itself.

## Key lesson

Keep these concerns separate:

```text
Kernel source/patch
        |
        v
Kernel configuration
        |
        v
Kernel build
        |
        +--> external module
        |
        v
Yocto package/image
```
