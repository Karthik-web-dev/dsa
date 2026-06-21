#include <iostream>
using namespace std;

//print name N times using recursision where N is user input
void printName(int i, int N) {
    // T.C = O(n), S.C = stack space = O(n)
    if (i > N) return;
    cout << "Akshay" << endl;
    printName(i+1, N);
}

void printNumTillN(int i, int N) {
    if (i > N) return;
    cout << i << endl;
    printNumTillN(i+1, N);
}

void printInOpp(int i, int N) {
    if (i == 0) return;
    cout << i << endl;
    printInOpp(i - 1, N);
}

void printNumBack(int i, int N) {
    if (i < 1) return;
    printNumBack(i - 1, N);
    cout << i << endl;
}

void printNumRevBack(int i, int N) {
    if (i > N) return;
    printNumRevBack(i+1, N);
    cout << i << endl;
}

int main() {
    int number;
    cout << "Enter number of times to print" << endl;
    cin >> number;
    // printName(1, number);
    // printNumTillN(1, number);
    // printInOpp(number, number);
    // printNumBack(number, number);
    printNumRevBack(1, number);
    return 0;
}