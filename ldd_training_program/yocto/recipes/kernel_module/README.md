# Kernel Module BitBake Recipe

A kernel module recipe should build against the kernel selected by the Yocto
machine/BSP.

Useful commands:

```bash
bitbake <module-recipe>
bitbake -c compile <module-recipe>
bitbake -c install <module-recipe>
bitbake -e <module-recipe>
```

Add the actual module source and recipe after the standalone driver works.
