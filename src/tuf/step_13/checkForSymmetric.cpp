#include <bits/stdc++.h>
using namespace std;

bool isSymmHelper(TreeNode *left, TreeNode *right) {
  if (left == NULL || right == NULL) {
    return left == right;
  }

  if (left->val != right->val)
    return false;
  return isSymmHelper(left->left, right->right) &&
         isSymmHelper(left->right, right->left);
}

bool isSymm(TreeNode *root) {
  return root == NULL || isSymmHelper(root->left, root->right);
}

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

  ifstream input("input.txt");
  ofstream output("output.txt");

  if (input.is_open()) {
    cin.rdbuf(input.rdbuf());
    cout.rdbuf(output.rdbuf());
  }

  int n;
  if (!(cin >> n))
    return 0;

  vector<int> input_data;

  for (int y = 0; y < n; y++) {
    if (cin) {
      int x;
      cin >> x;
      input_data.push_back(x);
    }
  }

  for (int z = 0; z < input_data.size(); z++) {
    cout << input_data[z] << '\n';
  }

  return 0;
}
