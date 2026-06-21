#include<bits/stdc++.h>
using namespace std;

void sumOfN(int i, int s) { //Parameterized Way
    if (i < 1) {
        cout << s << endl;
        return;
    }
    // cout << sum << endl;
    sumOfN(i - 1, s + i);
}

int sumOfNFunc(int i) { //Functional Way
    if (i == 0) {
        return 0;
    }
    int sum = i + sumOfNFunc(i - 1);
    return sum;
}

int factOfNFunc(int i) {
    if (i == 0) {
        return 1;
    }
    return i * factOfNFunc(i - 1);
}

void factOfNPara(int i, int factorial) {
    if (i < 1) {
        cout << factorial << endl;
        return;
    }

    factOfNPara(i - 1, factorial * i);
}

int a[5] = {1,2,3,4,5};

void reverseAnArrayPara(int l, int r) {
    if (l >= r) {
        return;
    }
    int temp = a[l];
    a[l] = a[r];
    a[r] = temp;
    
    reverseAnArrayPara(l+1, r-1);
}

int n = 5;
void reverseAnArrayParaSingle(int i) {
    if (i >= n/2) {
        return;
    }

    int temp = a[i];
    a[i] = a[n - i - 1];
    a[n - i - 1] = temp;
    reverseAnArrayParaSingle(i + 1);
}

bool chk_palindrome(int i, string &s) {
    int n = s.size() - 1; //max index
    if (i >= s.size()/2) return true;
    if (s[i] != s[n - i]) return false;
    return chk_palindrome(i + 1, s);
}

int fab(int n) {
    if(n < 2) { //base condition
        return n == 0 ? 0 : 1;
    }

    int result = fab(n-1) + fab(n-2);
    return result; 
}

int main() {
    // sumOfN(10, 0);
    // int summation = sumOfNFunc(10);
    // cout << summation << endl;
    // cout << factOfNFunc(5) << endl;
    // factOfNPara(5, 1);
    // reverseAnArrayPara(0, 4);
    /* reverseAnArrayParaSingle(0);
    for (int i = 0; i < 5; i++)
    {
        cout<< a[i] << endl;
    } */

    // string str = "";
    // cout << chk_palindrome(0, str);

    cout << fab(10);
    return 0;
}