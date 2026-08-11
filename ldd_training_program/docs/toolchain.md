# Toolchain

## Native compiler

```bash
gcc --version
```

This builds for the host architecture.

## Cross compiler

```bash
arm-linux-gnueabihf-gcc --version
```

This targets ARM hard-float Linux when that toolchain matches the target.

## Kernel variables

```bash
export ARCH=arm
export CROSS_COMPILE=arm-linux-gnueabihf-
```

Always use the toolchain expected by the BSP/kernel version.
