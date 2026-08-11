# Yocto Troubleshooting From Training

## Python / old BitBake

Legacy Yocto/BitBake versions can fail with newer Python versions, for example
imports that were removed from `collections`.

Lesson:

```text
Old Yocto/BSP
      |
      v
Use supported host/container version
```

Do not randomly patch Python internals first.

## Missing locale

If the build reports `en_US.UTF-8` is unavailable, configure the container/host
locale according to the BSP requirements.

## BitBake as root

BitBake rejects root execution for normal builds.

Use a non-root user.

## qemu-native build error

An old qemu-native version can fail with newer host toolchains/libraries.

First inspect:

```bash
bitbake -c compile -f qemu-native
```

Then read the task log in the Yocto work directory.

## MACHINE mismatch

If BitBake says a machine is invalid:

```bash
bitbake-layers show-machines
```

Then choose a machine configuration actually supplied by the active BSP layers.
