// clang-format off
// ============================================================================
// 1628. 设计带解析函数的表达式树 - 方法一：栈建树 + 递归求值
// 【算法思路】
// 后缀表达式中运算符总紧跟在两个操作数之后，因此顺序扫描 postfix 并维护一个节点栈：遇到数字直接构造叶节点入栈；遇到运算符（+、-、*、/）则依次弹出右子节点和左子节点，挂到新运算符节点下后再压栈，最终栈顶即为整棵表达式树的根节点。
// 求值函数 evaluate() 递归计算：若为数字叶节点直接转为整数返回，否则先递归计算左右子树的值，再按当前运算符执行对应四则运算。
// 【图示推演】
// 以 postfix = [「3」,「4」,「+」,「2」,「*」,「7」,「/」] 为例：
// 入栈 3, 4 -> 遇 '+' 弹出 4(右), 3(左) 构造 (3+4) 入栈
// 入栈 2 -> 遇 '*' 构造 ((3+4)*2) 入栈；入栈 7 -> 遇 '/' 构造 (((3+4)*2)/7)
// evaluate() 自底向上求值：3+4=7 -> 7*2=14 -> 14/7=2
// 【复杂度分析】
// 时间复杂度：O(n)，建树与求值均对每个节点访问一次。
// 空间复杂度：O(n)，栈与表达式树共存储 n 个节点。
// ============================================================================
// clang-format on

/**
 * This is the interface for the expression tree Node.
 * You should not remove it, and you can define some classes to implement it.
 */

class Node {
public:
    virtual ~Node(){};
    virtual int evaluate() const = 0;

protected:
    // define your fields here
    string val;
    Node* left;
    Node* right;
};

class MyNode : public Node {
public:
    MyNode(string val) {
        this->val = val;
    }

    MyNode(string val, Node* left, Node* right) {
        this->val = val;
        this->left = left;
        this->right = right;
    }

    int evaluate() const {
        // 叶节点直接解析为整数返回，运算符节点递归求左右子树值
        if (!(val == "+" || val == "-" || val == "*" || val == "/")) return stoi(val);
        auto leftVal = left->evaluate(), rightVal = right->evaluate();
        if (val == "+") return leftVal + rightVal;
        if (val == "-") return leftVal - rightVal;
        if (val == "*") return leftVal * rightVal;
        if (val == "/") return leftVal / rightVal;
        return 0;
    }
};

/**
 * This is the TreeBuilder class.
 * You can treat it as the driver code that takes the postinfix input
 * and returns the expression tree represnting it as a Node.
 */

class TreeBuilder {
public:
    Node* buildTree(vector<string>& postfix) {
        stack<MyNode*> stk;
        for (auto s : postfix) {
            MyNode* node;
            if (s == "+" || s == "-" || s == "*" || s == "/") {
                // 注意后缀表达式栈中先弹出右操作数，再弹出左操作数
                auto right = stk.top();
                stk.pop();
                auto left = stk.top();
                stk.pop();
                node = new MyNode(s, left, right);
            } else {
                node = new MyNode(s);
            }
            stk.push(node);
        }
        // 扫描完成后栈中唯一剩余节点即为表达式树根节点
        return stk.top();
    }
};

/**
 * Your TreeBuilder object will be instantiated and called as such:
 * TreeBuilder* obj = new TreeBuilder();
 * Node* expTree = obj->buildTree(postfix);
 * int ans = expTree->evaluate();
 */