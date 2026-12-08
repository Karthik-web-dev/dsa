#include <bits/stdc++.h>
using namespace std;

struct TreeNode {
  int val;
  TreeNode *left;

  TreeNode *right;
  TreeNode() : val(0), left(nullptr), right(nullptr) {}
  TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
  TreeNode(int x, TreeNode *left, TreeNode *right)
      : val(x), left(left), right(right) {}
};

TreeNode *insert(TreeNode *root, int val) {
  if (root == NULL)
    return new TreeNode(val);
  TreeNode *cur = root;
  while (true) {
    if (root->val <= val) {
      if (cur->right != NULL)
        cur = cur->right;
      else {
        cur->right = new TreeNode(val);
        break;
      }
    } else {
      if (cur->left != NULL)
        cur = cur->left;
      else {
        cur->left = new TreeNode(val);
        break;
      }
    }
  }
  return root;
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
