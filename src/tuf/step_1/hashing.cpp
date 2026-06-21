#include<bits/stdc++.h>
using namespace std;

//int arr[1e7]; //10^7 array (only when globally)
//You don't need to do = {0} if declaring array globally

void int_hash() {
	int n;
	cin >> n;
	int arr[n]; //array max size of int is 10^6 (inside main) -> Segmentation fault
	for (int i = 0; i < n; i++) {
		cin >> arr[i];
	}

	//precompute
	int hash[13] = {0};
	for (int i = 0; i < n; i++) {
		hash[arr[i]] += 1;
	}

	int q;
	cin >> q;
	while (q--) {
		int number;
		cin >> number;
		//fetch
		cout << hash[number] << endl;
	}
}

void lower_case_hash() {
	string s;
	cin >> s;

	int hash[26] = {0};
	for (const char c: s) {
		hash[c - 'a']++;
	}

	int q;
	cin >> q;
	while (q--) {
		char character;
		cin >> character;
		cout << hash[character - 'a'] << endl;
	}
}

void string_hash() {
	string s;
	cin >> s;

	int hash[256] = {0}; //upper limit for character hashing
	for (const char c: s) {
		hash[c]++;
	}

	int q;
	cin >> q;
	while (q--) {
		char character;
		cin >> character;
		cout << hash[character] << endl;
	}
}
void int_hash_map() {
	int n;
	cin >> n;
	int arr[n];
	for (int i = 0; i < n; i++) {
		cin >> arr[i];
	}

	//precompute
	map<int, int> mpp;
	for (int i = 0; i < n; i++) {
		mpp[arr[i]]++;
	}

	//fetch
	int q;
	cin >> q;
	while (q--) {
		int number;
		cin >> number;
		cout << mpp[number] << endl;
	}
}

void str_hash_map() {
	string s;
	cin >> s;

	map<char, int> mpp;
	for (char c : s) {
		mpp[c]++;
	}

	int q;
	cin >> q;
	while (q--) {
		char character;
		cin >> character;
		cout << mpp[character] << endl;
	}
}


// HOMEWORK

vector<vector<int>> countFrequencies(vector<int>& nums) {
	vector<vector<int>> result;

	map<int, int> mpp;
	for (int i = 0; i < nums.size(); i++) {
		mpp[nums[i]]++;
	}

	for (auto it : mpp) {
		vector<int> element = {it.first, it.second};
		result.push_back(element);
	}
	return result;
}

int mostFrequentElement(vector<int>& nums) {
	map<int, int> mpp;
	for (int i = 0; i < nums.size(); i++) {
		mpp[nums[i]]++;
	}

	int output = 0;
	// int prevEle = 0;
	int maxFreq = 0;
	for (auto it : mpp) {
		// cout << it.first << it.second << endl;
		if (maxFreq < it.second) {
			maxFreq = it.second;
			output = it.first;
		}
	}
	// cout << output << prevEle << maxFreq << endl;
	return output;
}

//END OF HOMEWORK


int main() {
	freopen("input.txt", "r", stdin);
	freopen("output.txt", "w", stdout);
	freopen("error.txt", "w", stderr);

	// int_hash();
	// lower_case_hash();
	// string_hash();
	// int_hash_map();
	// str_hash_map();

	vector<int> input;
	int n;
	cin >> n;
	for (int i = 0; i < n; i++) {
		int nums;
		cin >> nums;
		input.push_back(nums);
	}

	/* cout << "[";
	vector<vector<int>> result = countFrequencies(input);
	for (auto val : result) {
		cout << "[";
		cout << val[0] << ", " << val[1];
		cout << "]" << ", ";
	}
	cout << "]"; */

	cout << mostFrequentElement(input);

	return 0;

}