#include <iostream>

using namespace std;

int main() {
    cout << "Hello, World!" << endl;

    // Square pattern 
    // 1234
    // 1234
    // 1234
    // 1234
    int n;
    cout << "Enter a number : ";
    cin >> n;
    for(int i = 1; i <=n; i++){
        for(int j =1; j<=n; j++){
            cout << j << " ";
        }
        cout << endl;
    }



    // Pattern 
    // *****
    // *****
    // *****
    // *****

    int x;
    cout << "Enter a number : ";
    cin >> x;
    for(int i = 1; i <=x; i++){
        for(int j =1; j<=x; j++){
            cout << "* ";
        }
        cout << endl;
    }



    // pattern
    // ABCD
    // ABCD
    // ABCD
    // ABCD

    int m;
    cout << "Enter a number : ";        
    cin >> m;
    for(int i = 1; i <=m; i++){
        for(char ch = 'A'; ch < 'A' + m; ch++){
            cout << ch << " ";
        }
        cout << endl;
    }




    // pattern 
    // 123
    // 456
    // 789

    int p;
    cout << "Enter a number : ";
    cin >> p;
    int count = 1;
    for(int i = 1; i <= p; i++){    
        for(int j = 1; j <= p; j++){
            cout << count << " ";
            count++;
        }
        cout << endl;
    }







    // pattern
    // ABCD
    // EFGH
    // IJKL

    int q = 4;
    char ch = 'A';
    for(int i = 1; i <= q; i++){    
       for(int f = 1; f <=q;  f++){
            cout << ch << " ";
            ch++;
        }
        cout << endl;
    }




    // triangle patterns 
    // *
    // * *
    // * * *
    // * * * *

    int n = 6;
    for(int i = 1; i <= n; i++){
        for(int j = 1; j <= i; j++){
            cout << "* ";
        }
        
        cout << endl;
    }




    // Pattern
    // 1
    // 2 2
    // 3 3 3
    // 4 4 4 4

    int r = 5;
    for(int i = 1; i <= r; i++){
        for(int j = 1; j <= i; j++){
            cout << i << " ";
        }
        
        cout << endl;
    }   




    // Pattern
    // A
    // B B
    // C C C
    // D D D D

    int s = 5;
    char ch = 'A';
    for(int i = 1; i <= s; i++){
        for(int j = 1; j <= i; j++){
            cout << ch << " ";
        }
        ch++;
        cout << endl;
    }





    // Pattern 
    // 1
    // 1 2
    // 1 2 3
    // 1 2 3 4

    int e = 4 ;
    for( int i = 0; i <= e; i++){
        for (int j =0; j<= i; j++){
            cout << j+1 << " ";
        }
        cout << endl;
    }




    // Pattern
    // 1
    // 2 1
    // 3 2 1
    // 4 3 2 1

    int f = 5;
    for( int i = 1; i <= f; i++){
        for (int j =i; j>0; j--){
            cout << j<< " ";
        }
        cout << endl;
    }





    // Pattern
    // 1 
    // 2 3
    // 4 5 6
    // 7 8 9 10

    int g = 4;
    int num = 1;
     for(int i = 1; i <= g; i++){
        for(int j = 1; j <= i; j++){
            cout << num << " ";
            num++;
        }
        
        cout << endl;
    }   


    // Pattern
    // A
    // B C
    // D E F
    // G H I J

    int y = 5;
    char ch1 = 'A';
    for(int i = 1; i <= y; i++){
        for(int j = 1; j <= i; j++){
            cout << ch1 << " ";
            ch1++;
        }
        cout << endl;
    }





    return 0;
    
}



