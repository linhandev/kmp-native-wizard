// Driver program for Kotlin/Native shared library
#include <iostream>
extern "C" {
    // The entry point function exported from Kotlin/Native
    int kotlin_main();
}

int main(int argc, char** argv) {
    std::cout << "Calling Kotlin/Native shared library entry point..." << std::endl;
    int result = kotlin_main();
    std::cout << "Done. Return code: " << result << std::endl;
    return result;
}
