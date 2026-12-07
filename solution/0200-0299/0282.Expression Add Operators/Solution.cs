// ============================================================================
// 282. 给表达式添加运算符 - 方法二：记忆化区间分治（按运算符优先级分层）
//
// 【题目描述】
// 给定一个仅包含数字 0-9 的字符串 num 和一个目标值整数 target ，在 num 的数字之间添加 二元 运算符（不是一元）+、- 或 * ，返回 所有 能够得到 target 的表达式。
//
// 注意，返回表达式中的操作数 不应该 包含前导零。
//
// 注意，一个数字可以包含多个数位。
//
// 示例 1:
//
// 输入: num = "123", target = 6
// 输出: ["1+2+3", "1*2*3"]
// 解释: “1*2*3” 和 “1+2+3” 的值都是6。
//
// 示例 2:
//
// 输入: num = "232", target = 8
// 输出: ["2*3+2", "2+3*2"]
// 解释: “2*3+2” 和 “2+3*2” 的值都是8。
//
// 示例 3:
//
// 输入: num = "3456237490", target = 9191
// 输出: []
// 解释: 表达式 “3456237490” 无法得到 9191 。
//
// 提示：
//
// - 1 <= num.length <= 10
//
// - num 仅含数字
//
// - -2^31 <= target <= 2^31 - 1
//
// 【算法思路】
// 按运算符优先级将区间 [left, right] 的表达式构造分为 3 个层级：level=0 处理低优先级 +╱-，level=1 处理高优先级 *，level=2 将区间整体解析为无前导零的整数。
// 对于 level < 2，一方面枚举分割点 i 将左半部分按同级（保持左结合性）递归、右半部分按 level+1 递归并组合运算；另一方面将 [left, right] 直接整体下放给 level+1，表示当前层不插入运算符。
// 利用三维记忆化数组 results[left, right, level] 缓存子区间的所有合法表达式节点，最终在 [0, n-1, 0] 中筛选 Value == target 的表达式输出。
//
// 【图示推演】
// 示例：num = 「232」, target = 8
// Search(0, 2, level=0):
//   分割 i=2: 左 Search(0,1,0) 含 「2*3」(值6), 右 Search(2,2,1) 含 「2」(值2)
//     组合 '+' -> 「2*3+2」 = 8 (命中 target)
//   分割 i=1: 左 Search(0,0,0) 含 「2」(值2), 右 Search(1,2,1) 含 「3*2」(值6)
//     组合 '+' -> 「2+3*2」 = 8 (命中 target)
//
// 【复杂度分析】
// - 时间复杂度：受限于所有合法表达式的总数，最坏情况下为指数级 O(4^n)。
// - 空间复杂度：记忆化表需保存每个子区间生成的所有表达式树节点，最坏为指数级。
// ============================================================================

public class Expression {
    public long Value;

    public override string ToString() {
        return Value.ToString();
    }
}

public class BinaryExpression : Expression {
    public char Operator;

    public Expression LeftChild;
    public Expression RightChild;

    public override string ToString() {
        return string.Format("{0}{1}{2}", LeftChild, Operator, RightChild);
    }
}

public class Solution {
    public IList<string> AddOperators(string num, int target) {
        var results = new List<string>();
        if (string.IsNullOrEmpty(num)) return results;
        this.num = num;
        // 三维记忆化表 results[left, right, level] 缓存各优先级层级的表达式
        this.results = new List<Expression>[num.Length, num.Length, 3];
        foreach (var ex in Search(0, num.Length - 1, 0)) {
            if (ex.Value == target) {
                results.Add(ex.ToString());
            }
        }
        return results;
    }

    private string num;
    private List<Expression>[,,] results;

    private List<Expression> Search(int left, int right, int level) {
        // 若当前子区间与优先级层级已计算过，直接复用缓存结果
        if (results[left, right, level] != null) {
            return results[left, right, level];
        }
        var result = new List<Expression>();
        if (level < 2) {
            // 枚举分割点 i：左侧保持同级以维持左结合性，右侧进入更高优先级 level + 1
            for (var i = left + 1; i <= right; ++i) {
                List<Expression> leftResult, rightResult;
                leftResult = Search(left, i - 1, level);
                rightResult = Search(i, right, level + 1);
                foreach (var l in leftResult) {
                    foreach (var r in rightResult) {
                        var newObjects = new List<Tuple<char, long>>();
                        // level=0 组合加减运算，level=1 组合乘法运算
                        if (level == 0) {
                            newObjects.Add(Tuple.Create('+', l.Value + r.Value));
                            newObjects.Add(Tuple.Create('-', l.Value - r.Value));
                        }
                        else {
                            newObjects.Add(Tuple.Create('*', l.Value * r.Value));
                        }
                        foreach (var newObject in newObjects) {
                            result.Add(new BinaryExpression {
                                Value = newObject.Item2,
                                Operator = newObject.Item1,
                                LeftChild = l,
                                RightChild = r
                            });
                        }
                    }
                }
            }
        }
        else {
            // level=2 解析纯数字操作数，长度大于 1 且首字符为 '0' 时禁止前导零
            if (left == right || num[left] != '0') {
                long x = 0;
                for (var i = left; i <= right; ++i) {
                    x = x * 10 + num[i] - '0';
                }
                result.Add(new Expression {
                    Value = x
                });
            }
        }
        // 当前层也可不插入运算符，直接继承更高优先级层级的表达式
        if (level < 2) {
            result.AddRange(Search(left, right, level + 1));
        }
        return results[left, right, level] = result;
    }
}
