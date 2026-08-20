# Kernel Module BitBake Recipe

This directory now contains a small `hello-driver` example in addition to the
existing documentation.

## Build

Add this directory to an active layer or copy the recipe into a recipe area
already included by `bblayers.conf`.

Then:

```bash
bitbake hello-driver
```

For debugging:

```bash
bitbake -c clean hello-driver
bitbake -c compile hello-driver
bitbake -c install hello-driver
bitbake -e hello-driver | grep -E '^(KERNEL_VERSION|PACKAGES)='
```

## Why `inherit module`?

It connects the external-module build to the kernel selected by the active
Yocto machine/BSP.

## If the module is not installable into the image

Do not guess the package name. Inspect:

```bash
bitbake -e hello-driver | grep '^PACKAGES='
```

Then check the generated packages under the deploy/package work directories
and add the correct package to the image configuration.
