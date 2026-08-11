# ARM Cross Compilation

## Host vs target

```text
Host:
x86_64 Ubuntu
     |
     | arm-linux-gnueabihf-
     v
Target:
ARM i.MX6ULL
```

## Variables

```bash
export ARCH=arm
export CROSS_COMPILE=arm-linux-gnueabihf-
```

## Verify

```bash
which ${CROSS_COMPILE}gcc
${CROSS_COMPILE}gcc --version
```

If the compiler is missing, install/use the correct BSP toolchain rather than
mixing incompatible host compilers.
