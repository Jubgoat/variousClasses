#pragma once
#include <iostream>
#include <iomanip>
#include <limits>

/* Zachary Crostreet CS-210 3-23-2025 */


class Clock {
private:
	int hour; // 0-23
	int minute; // 0-59
	int second; // 0-59

public:
	Clock();  // Constructor to initialize the clock
	void setTime(int h, int m, int s);  // set time
	void display12HourClock() const;  // Function for displaying 12hour clock
	void display24HourClock() const;  // Function for displaying 24hour clock
};

Clock::Clock() {
	hour = 12; // Default time
	minute = 0;
	second = 0;
}

void Clock::setTime(int h, int m, int s) { // Set time
	hour = (h >= 0 && h < 24) ? h : 0; // If h is between 0 and 23, set h to h, else set h to 0
	minute = (m >= 0 && m < 60) ? m : 0; // If m is between 0 and 59, set m to m, else set m to 0
	second = (s >= 0 && s < 60) ? s : 0; // If s is between 0 and 59, set s to s, else set s to 0
}

void Clock::display12HourClock() const { // Display 12 hour clock
	std::cout << std::setfill('0') << std::setw(2) << hour % 12 << ":" // If hour is greater than 12, display hour % 12, else display hour
		<< std::setw(2) << minute << ":" << std::setw(2) << second // Display minute and second
		<< (hour < 12 ? " AM" : " PM") << std::endl; // If hour is less than 12, display AM, else display PM
}

void Clock::display24HourClock() const { // Display 24 hour clock
	std::cout << std::setfill('0') << std::setw(2) << hour << ":" // Display hour
		<< std::setw(2) << minute << ":" << std::setw(2) << second // Display minute and second
		<< std::endl; // Display new line
}

int main() { // Main function
	Clock clock; // Create clock object


	int h, m, s; // Variables for hour, minute, and second
	do { // Do while loop to get hour
		std::cout << "Enter hour (0-23): "; // Display message
		std::cin >> h; // Get input
	} while (h < 0 || h >= 24); // Loop until h is between 0 and 23

	do {
		std::cout << "Enter minute (0-59): "; // Display message
		std::cin >> m; // Get input
	} while (m < 0 || m >= 60); // Loop until m is between 0 and 59

	do { // Do while loop to get second
		std::cout << "Enter second (0-59): "; // Display message
		std::cin >> s; // Get input
	} while (s < 0 || s >= 60); // Loop until s is between 0 and 59

	clock.setTime(h, m, s); // Set time

	std::cout << "12-Hour Clock: "; // Display message
	clock.display12HourClock(); //	Display 12 hour clock

	std::cout << "24-Hour Clock: "; // Display message
	clock.display24HourClock(); // Display 24 hour clock

	return 0;
}

