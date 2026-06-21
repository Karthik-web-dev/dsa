#include<iostream>

using namespace std;

int extractandCountDigits(int N) {
    int i = 0;
    while (N > 0) {
        int lastDigit = N % 10;
        i = i + 1;
        cout << "Digit: " << i << " : " << lastDigit << "\n";
        N = N / 10;
    }
    return i;
}

void reverseNumber(int N) {
    int revNum = 0;
    while (N > 0) {
        int lastDigit = N%10;
        N = N/10;
        revNum = (revNum*10) + lastDigit;
    }
    cout << revNum << "\n";
}

void chkPalindrome(int N) {
    int originalNum = N;
    int revNum = 0;
    while (N > 0) {
        int lastDigit = N%10;
        // if (lastDigit == 0 ) {
        //     break;
        // }
        N = N/10;
        revNum = (revNum*10) + lastDigit;
    }

    cout << originalNum << " "<< revNum << endl;

    if (originalNum - revNum == 0) {
        cout << "Palindrome";
    } else {
        cout << "Not a palindrome";
    }
}

//for armstrong numbers just define sum = 0; and do sum = sum + ld*ld*ld; inside loop easy

void prtAllDiv(int N) { //T.C = O(n)
    for (int i = 1; i <= N; i++)
    {
        if (N % i == 0)
        {
            cout << i << endl;
        }
    }
    
}

void chkPrime(int N) {
    for (int i = 2; i < N; i++)
    {
        if (N % i == 0)
        {
            cout << "Not a prime" << endl;
            return;
        }
    }

    cout << "Prime";
    
}


int main() {
    // int output = extractandCountDigits(7789);
    // cout << "Number of digits are: " << output << "\n";

    // reverseNumber(10400);
    // chkPalindrome(1331);

    // prtAllDiv(36);
    chkPrime(14);
    return 0;
}