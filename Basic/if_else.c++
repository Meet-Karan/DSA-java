#include <bits/stdc++.h>
using namespace std;

int main(int argc, char const *argv[])
{
	// int n;
	// cout << "Enter a number : ";
	// cin >> n;
	// if (n % 2 == 0)
	// 	cout << n << " is even" << endl;
	// else
	// 	cout << n << " is odd" << endl;
		
	// return 0;


	// uppercase AND lowercase letters
	char ch;
	cout << "Enter a character : ";
	cin >> ch;	
	if (ch >= 'a' && ch <= 'z')
		cout << ch << " is a lowercase letter" << endl;
	else if (ch >= 'A' && ch <= 'Z')
		cout << ch << " is an uppercase letter" << endl;
	else
		cout << ch << " is not an alphabet" << endl;
}
