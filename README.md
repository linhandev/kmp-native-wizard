linux和鸿蒙一样是elf格式的so，社区的runtime无法解出kotlin打成so之后的崩溃栈符号

```
Calling Kotlin/Native shared library entry point...
Uncaught Kotlin exception: kotlin.ArithmeticException
    at 0   libKotlinNativeTemplate.so          0x7fe17c5064e2     0x0 + 140606430012642 
    at 1   libKotlinNativeTemplate.so          0x7fe17c50109b     0x0 + 140606429991067 
    at 2   libKotlinNativeTemplate.so          0x7fe17c5011db     0x0 + 140606429991387 
    at 3   libKotlinNativeTemplate.so          0x7fe17c50181b     0x0 + 140606429992987 
    at 4   libKotlinNativeTemplate.so          0x7fe17c529ff2     0x0 + 140606430158834 
    at 5   libKotlinNativeTemplate.so          0x7fe17c4f8805     0x0 + 140606429956101 
    at 6   libKotlinNativeTemplate.so          0x7fe17c4f8c13     0x0 + 140606429957139 
    at 7   libKotlinNativeTemplate.so          0x7fe17c4f8d53     kotlin_main + 35 
    at 8   driver                              0x55ce48eae1a7     0x0 + 94344474976679 
    at 9   libc.so.6                           0x7fe17bc27674     0x0 + 140606420711028 
    at 10  libc.so.6                           0x7fe17bc27728     __libc_start_main + 136 
    at 11  driver                              0x55ce48eae094     0x0 + 94344474976404 
run.sh: line 3: 66736 Aborted                    (core dumped) ./driver
➜  kmp-native-wizard git:(linux-so) 
```

[![official JetBrains project](https://jb.gg/badges/official-plastic.svg)](https://confluence.jetbrains.com/display/ALL/JetBrains+on+GitHub)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0-blue.svg?style=flat&logo=kotlin)](https://kotlinlang.org)

# Kotlin/Native Template

A mostly-empty template to get started creating a Kotlin/Native project. 

## Getting Started

1. On the project page, click on the `Use this template` button
2. Click on the `Create a new repository` drop-down item
3. Fill in the details of the new repository you'll be creating under your account
4. Click the `Create repository` button
5. Browse to your repository and make the needed changes there.

## Code of conduct

Please read [our code of conduct](https://github.com/jetbrains#code-of-conduct).

## License

The [kmp-native-wizard template](https://github.com/Kotlin/kmp-native-wizard/) is licensed under [CC0](https://creativecommons.org/publicdomain/zero/1.0/deed.en).
