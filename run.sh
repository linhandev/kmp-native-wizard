./gradlew build
g++ -o driver src/driver/driver.cpp -Lbuild/bin/native/debugShared -lKotlinNativeTemplate -Wl,-rpath,build/bin/native/debugShared
./driver 