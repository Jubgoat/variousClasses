/*
 * Calculator.cpp
 *
 *  Date: [Enter date]
 *  Author: [Your Name]
 */

#include <iostream>

using namespace std;

void main()
{
	char statement[100];
	int op1, op2;
	char operation;
	char answer = 'Y';
	while (tolower(answer) == 'y') {
		cout << "Enter expression (for example: 3 + 3): ";
		cin >> op1 >> operation >> op2;
		
		if (operation == '+') {
			cout << op1 << " + " << op2 << " = " << op1 + op2 << endl;
		}
		if (operation == '-') {
			cout << op1 << " + " << op2 << " = " << op1 + op2 << endl;
		}
		if (operation == '*') {
			cout << op1 << " + " << op2 << " = " << op1 + op2 << endl;
		}
		if (operation == '/') {
			cout << op1 << " + " << op2 << " = " << op1 + op2 << endl;
		}
		cout << "Do you wish to evaluate another expression? (Y/N) " << endl;
		cin >> answer;
		answer = tolower(answer);
		}
	cout << "Thank you for using the calculator!" << endl;
	return ;
}