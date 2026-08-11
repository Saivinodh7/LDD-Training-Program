# Yocto / BitBake

## Build architecture

```text
Yocto
 |
 +-- Poky
 +-- BitBake
 +-- BSP layers
 +-- Recipes
 +-- Configuration
 |
 v
U-Boot + Kernel + DTB + RootFS
```

## Typical setup

```bash
source oe-init-build-env build
```

or use the BSP's provided setup script:

```bash
./<bsp>-setup-release.sh -b build
```

## Check configuration

```bash
grep -E '^(MACHINE|DISTRO) *=' conf/local.conf
bitbake-layers show-layers
```

## Build

```bash
bitbake <image>
```

## Useful tasks

```bash
bitbake -c clean <recipe>
bitbake -c fetch <recipe>
bitbake -c configure <recipe>
bitbake -c compile <recipe>
bitbake -c install <recipe>
bitbake -e <recipe>
```

## Important training lesson

The target machine must be supported by the BSP layers. Do not select a
machine name merely because it resembles the board name.

The training work used:

```text
MACHINE = "myd-y6ull14x14"
```

in the relevant BSP environment.

Always verify the machine configuration exists in the active layers.
