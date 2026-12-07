// clang-format off
// ============================================================================
// 1628. 设计带解析函数的表达式树 - 方法一：栈建树 + 递归求值
// 【题目描述】
// 给定一个算术表达式的后缀表示法的标记（token） postfix ，构造并返回该表达式对应的二叉表达式树。
//
// 后缀表示法是一种将操作数写在运算符之前的表示法。例如，表达式 4*(5-(2+7)) 的后缀表示法表示为数组 postfix = ["4","5","7","2","+","-","*"] 。
//
// 抽象类 Node 需要用于实现二叉表达式树。我们将通过 evaluate 函数来测试返回的树是否能够解析树中的值。你不可以移除 Node 类，但你可以按需修改此类，也可以定义其他类来实现它。
//
// 二叉表达式树是一种表达算术表达式的二叉树。二叉表达式树中的每一个节点都有零个或两个子节点。 叶节点（有 0 个子节点的节点）表示操作数，非叶节点（有 2 个子节点的节点）表示运算符： '+' （加）、 '-' （减）、 '*' （乘）和 '/' （除）。
//
// 我们保证任何子树对应值的绝对值不超过 10^9 ，且所有操作都是有效的（即没有除以零的操作）
//
// 进阶： 你可以将表达式树设计得更模块化吗？例如，你的设计能够不修改现有的 evaluate 的实现就能支持更多的操作符吗？
//
// 示例 1:
//
// [图示见题面]
//
// 输入： s = ["3","4","+","2","*","7","/"]
// 输出： 2
// 解释： 此表达式可解析为上述二叉树，其对应表达式为 ((3+4)*2)/7) = 14/7 = 2.
//
// 示例 2:
//
// [图示见题面]
//
// 输入: s = ["4","5","7","2","+","-","*"]
// 输出: -16
// 解释: 此表达式可解析为上述二叉树，其对应表达式为 4*(5-(2+7)) = 4*(-4) = -16.
//
// 提示:
//
// - 1 <= s.length < 100
//
// - s.length 是奇数。
//
// - s 包含数字和字符 '+' 、 '-' 、 '*' 以及 '/' 。
//
// - 如果 s[i] 是数，则对应的整数不超过 10^5 。
//
// - s 保证是一个有效的表达式。
//
// - 结果值和所有过程值的绝对值均不超过 10^9 。
//
// - 保证表达式不包含除以零的操作。
//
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