    #include<iostream>
using namespace std;

void pattern1(int n) {                                           
    for (int i=0; i<n; i++) {
        for (int j=0; j<n; j++) {
            cout << "*";
        }
        cout << endl;
    }
    cout <<endl;
}

void pattern2(int n) {
    for (int i=0; i<n; i++) {
        for (int j=0; j<=i; j++) {
            cout << "* ";
        }
        cout << endl;
    }
}

void pattern3(int n) {
    for (int i=0; i<n; i++) {
        for (int j=0; j<=i; j++) {
            cout << j+1;
        }
        cout << endl;
    }
}

void pattern4(int n) {
    for (int i=1; i<=n; i++) {
        for(int j=0; j<i; j++) {
            cout << i;
        }
        cout << endl;
    }
}

void pattern5(int n) {
    for (int i=0; i<n; i++) {
        for (int j=n; j>i; j--) {
            cout << "* ";
        }
        cout << endl;
    }
}

void pattern6(int n) {
    for(int i=0; i<n; i++) {
        for(int j=n; j>i; j--) {
            cout<<n-j+1;
        }
        cout << endl;
    }
}

void pattern7(int n) {
    for(int i=0; i<n; i++) {
        //space
        
        for(int k=0; k<n-i-1; k++) {
            cout << " ";
        }

        //star
        for (int j=0; j<(2*i+1); j++) {
            cout<<"*";
        }
        
        //space
        for(int l=0; l<n-i-1; l++) {
            cout << " ";
        }
        cout << endl;
    }
}

void pattern8(int n) {
    for (int i = 0; i < n; i++)
    {
        for(int j=0; j < i; j++) {
            cout << " ";
        }

        for(int k=0; k < 2*n-(2*i+1); k++) {
            cout << "*";
        }

        for(int j=0; j < i; j++) {
            cout << " ";
        }
        cout << endl;
        
        
        
    } 
}

void pattern9(int n) {
    pattern7(n);
    pattern8(n);
}

void pattern10(int n) {
    pattern2(n);
    pattern5(n-1);
}

void pattern11(int n) {
    for (int i = 0; i < n; i++) {
        string star = (i % 2) ? "1" : "0";
        for (int j=0; j <= i; j++) {
            if (star == "1") {
                cout << "0";
                star="0";
            }
            else {
                cout << "1";
                star="1";
            }
        }
        cout << endl;   
    }
}

void pattern12(int n) {
    for (int i = 0; i < n; i++) {
        for (int j = 0; j <= i; j++)    
        {
            cout << j+1;
        }

        for (int k = 0; k < (2*n-2*i-2); k++) {
            cout << " ";
        }

        for(int l=0; l <= i ; l++) {
            cout << i-l+1;
            
        }
        cout << endl;
    }
    
}

void pattern13_a(int n) {
    for (int i=1; i <= n; i++) {
        for (int j=0; j < i; j++) {
            int a = 1 + i*(i-1)/2 + j;
            cout << a << " ";
        }
        cout << endl;
    }
}

void pattern13_b(int n) {
    int num = 1;
    for(int i=1; i <= n; i++) {
        for (int j = 1; j <= i; j++)
        {
            cout << num << " ";
            num = num + 1;
        }
        cout << endl;
    }
}

void pattern14(int n) {
    for (int i = 0; i < n; i++) {
        for (int j = 0; j <= i; j++) {
            cout << char(65 + j);
        }
        cout << endl;
    }
    
}

void pattern15(int n) { //redo
    for (int i = 0; i < n; i++) {
            for (char ch = 'A'; ch <= 'A' + n - i - 1; ch++) {
                cout << ch << " ";
            }
            cout << endl;
    }
}

void pattern16(int n) { //REDO
    for (int i = 0; i < n; i++) {
        char ch = 'A'+i;
        for (int j =0; j <= i; j++) {
            cout << ch << " ";
        }
        cout<< endl;
    }
}

void pattern17(int n) { //redo, breakpoint logic didnt click
    for (int i = 0; i < n; i++) {
        char ch = 'A';
        int breakpoint = (2*i+1)/2;
        for (int j = n - 1; j > i; j--) {
            cout << " ";
        }

        for (int k = 0; k < 2*i+1; k++) {
            cout <<ch;
            if (k < breakpoint)  {
                ch++;
            } else {
                ch--;
            }
        }

        for (int l = 0; l < i; l++) {
            cout << " ";
        }
        cout << endl;
    }
    
}

void pattern18(int n) { //redo, cannot figure out reverse
    for (int i = 0; i < n; i++) {
        for (char ch = 'E' - i; ch <= 'E'; ch++)
        {
            cout << ch << " ";
        }
        cout << endl;
    }
    
}

void pattern19(int n) {
    for (int i = 0; i < n; i++) {
        int j = n;
        int k = 0;
        int l = n;
        for (j;j > i; j--) {
            cout << "*";
        }
        for (k;k < 2*i; k++) {
            cout << " ";
        }
        for (l;l > i; l--) {
            cout << "*";
        }
        cout << endl; 
    }
    for (int i = 0; i < n; i++)
    {
        int j = 0;
        int k = n;
        int l = 0;
    
        for (j;j <= i; j++) {
            cout << "*";
        }
        for (k;k >= 2*i-2; k--) {
            cout << " ";
        }
        for (l;l <= i; l++) {
            cout << "*";
        }
        cout << endl;
    }
    
}

int main() {
   pattern19(5);
   return 0;
} 