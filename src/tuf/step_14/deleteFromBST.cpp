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

TreeNode *findLastRight(TreeNode *root) {
  if (root->right == NULL)
    return root;
  return findLastRight(root->right);
}

TreeNode *helper(TreeNode *root) {
  if (root->right == NULL)
    return root->left;
  else if (root->left == NULL)
    return root->right;
  TreeNode *rightChild = root->right;
  TreeNode *lastRight = findLastRight(root->left);
  lastRight->left = rightChild;
  return root->left;
}

TreeNode *deleteBST(TreeNode *root, int key) {
  if (root == NULL)
    return NULL;

  if (root->val == key)
    return helper(root);

  TreeNode *dummy = root;

  while (root != NULL) {
    if (root->val > key) {
      if (root->left != NULL && root->left->val == key) {
        root->left = helper(root->left);
        break;
      } else {
        root = root->left;
      }
    } else {
      if (root->right != NULL && root->right->val == key) {
        root->right = helper(root->right);
        break;
      } else {
        root = root->right;
      }
    }
  }

  return dummy;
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
