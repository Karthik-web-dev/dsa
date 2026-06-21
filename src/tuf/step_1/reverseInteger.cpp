#include <bits/stdc++.h> 
using namespace std;

int reverse(int N) {
    // N = N > 0 ? N : -N;
    int lastDigit=0;
    int revNum=0;

    while(N != 0) {        
        lastDigit = N % 10;
        if((revNum > INT_MAX / 10 || (revNum == INT_MAX / 10 && lastDigit > 7)) || 
            revNum < INT_MIN / 10 || (revNum == INT_MIN / 10 && lastDigit < -8)) {
            return 0;
        }
        revNum = (revNum*10) + lastDigit;
        N = N / 10;
    }
    return revNum;
}

int main() {
    cout << reverse(-8) << endl;
    return 0;
}