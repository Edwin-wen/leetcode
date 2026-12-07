// clang-format off
// ============================================================================
// 1600. 王位继承顺序 - 方法二：显式栈前序遍历
//
// 【题目描述】
// 一个王国里住着国王、他的孩子们、他的孙子们等等。每一个时间点，这个家庭里有人出生也有人死亡。
//
// 这个王国有一个明确规定的王位继承顺序，第一继承人总是国王自己。我们定义递归函数 Successor(x, curOrder) ，给定一个人 x 和当前的继承顺序，该函数返回 x 的下一继承人。
//
// Successor(x, curOrder):
// 如果 x 没有孩子或者所有 x 的孩子都在 curOrder 中：
// 如果 x 是国王，那么返回 null
// 否则，返回 Successor(x 的父亲, curOrder)
// 否则，返回 x 不在 curOrder 中最年长的孩子
//
// 比方说，假设王国由国王，他的孩子 Alice 和 Bob （Alice 比 Bob 年长）和 Alice 的孩子 Jack 组成。
//
// - 一开始， curOrder 为 ["king"].
//
// - 调用 Successor(king, curOrder) ，返回 Alice ，所以我们将 Alice 放入 curOrder 中，得到 ["king", "Alice"] 。
//
// - 调用 Successor(Alice, curOrder) ，返回 Jack ，所以我们将 Jack 放入 curOrder 中，得到 ["king", "Alice", "Jack"] 。
//
// - 调用 Successor(Jack, curOrder) ，返回 Bob ，所以我们将 Bob 放入 curOrder 中，得到 ["king", "Alice", "Jack", "Bob"] 。
//
// - 调用 Successor(Bob, curOrder) ，返回 null 。最终得到继承顺序为 ["king", "Alice", "Jack", "Bob"] 。
//
// 通过以上的函数，我们总是能得到一个唯一的继承顺序。
//
// 请你实现 ThroneInheritance 类：
//
// - ThroneInheritance(string kingName) 初始化一个 ThroneInheritance 类的对象。国王的名字作为构造函数的参数传入。
//
// - void birth(string parentName, string childName) 表示 parentName 新拥有了一个名为 childName 的孩子。
//
// - void death(string name) 表示名为 name 的人死亡。一个人的死亡不会影响 Successor 函数，也不会影响当前的继承顺序。你可以只将这个人标记为死亡状态。
//
// - string[] getInheritanceOrder() 返回 除去 死亡人员的当前继承顺序列表。
//
// 示例：
//
// 输入：
// ["ThroneInheritance", "birth", "birth", "birth", "birth", "birth", "birth", "getInheritanceOrder", "death", "getInheritanceOrder"]
// [["king"], ["king", "andy"], ["king", "bob"], ["king", "catherine"], ["andy", "matthew"], ["bob", "alex"], ["bob", "asha"], [null], ["bob"], [null]]
// 输出：
// [null, null, null, null, null, null, null, ["king", "andy", "matthew", "bob", "alex", "asha", "catherine"], null, ["king", "andy", "matthew", "alex", "asha", "catherine"]]
//
// 解释：
// ThroneInheritance t= new ThroneInheritance("king"); // 继承顺序：king
// t.birth("king", "andy"); // 继承顺序：king > andy
// t.birth("king", "bob"); // 继承顺序：king > andy > bob
// t.birth("king", "catherine"); // 继承顺序：king > andy > bob > catherine
// t.birth("andy", "matthew"); // 继承顺序：king > andy > matthew > bob > catherine
// t.birth("bob", "alex"); // 继承顺序：king > andy > matthew > bob > alex > catherine
// t.birth("bob", "asha"); // 继承顺序：king > andy > matthew > bob > alex > asha > catherine
// t.getInheritanceOrder(); // 返回 ["king", "andy", "matthew", "bob", "alex", "asha", "catherine"]
// t.death("bob"); // 继承顺序：king > andy > matthew > bob（已经去世）> alex > asha > catherine
// t.getInheritanceOrder(); // 返回 ["king", "andy", "matthew", "alex", "asha", "catherine"]
//
// 提示：
//
// - 1 <= kingName.length, parentName.length, childName.length, name.length <= 15
//
// - kingName，parentName， childName 和 name 仅包含小写英文字母。
//
// - 所有的参数 childName 和 kingName 互不相同。
//
// - 所有 death 函数中的死亡名字 name 要么是国王，要么是已经出生了的人员名字。
//
// - 每次调用 birth(parentName, childName) 时，测试用例都保证 parentName 对应的人员是活着的。
//
// - 最多调用 10^5 次birth 和 death 。
//
// - 最多调用 10 次 getInheritanceOrder 。
//
// 【算法思路】
// 与方法一相同，王位继承顺序对应多叉树的前序遍历，用哈希表 g 记录子女列表、集合 dead 标记去世成员。
// 当家族树退化为极长的单链时，递归 DFS 可能导致栈溢出。改用显式栈 stk 模拟前序遍历：初始将国王压栈，每次弹出栈顶 x，若 x 未去世则加入答案。
// 随后将 x 的子女列表按逆序压入栈中，保证最年长的孩子位于栈顶并优先被弹出访问。
//
// 【图示推演】
// 假设家族树：king -> [Alice, Bob]，Alice -> [Jack]，Alice 已去世：
//   初始栈: [king]
//   弹出 king -> 输出 king，逆序压入 Bob, Alice -> 栈: [Bob, Alice]
//   弹出 Alice -> 已去世跳过，压入 Jack -> 栈: [Bob, Jack]
//   弹出 Jack -> 输出 Jack -> 栈: [Bob]
//   弹出 Bob -> 输出 Bob -> 栈空，结果: [「king」, 「Jack」, 「Bob」]。
//
// 【复杂度分析】
// 时间复杂度：birth 和 death 均为 O(1)；getInheritanceOrder 为 O(n)，n 为家族总人数。
// 空间复杂度：O(n)，用于存储树结构、死亡集合及显式遍历栈。
// ============================================================================
// clang-format on

class ThroneInheritance {
    private String king;
    private Set<String> dead = new HashSet<>();
    private Map<String, List<String>> g = new HashMap<>();

    public ThroneInheritance(String kingName) {
        king = kingName;
    }

    public void birth(String parentName, String childName) {
        g.computeIfAbsent(parentName, k -> new ArrayList<>()).add(childName);
    }

    public void death(String name) {
        dead.add(name);
    }

    public List<String> getInheritanceOrder() {
        List<String> ans = new ArrayList<>();
        // 使用双端队列作为显式栈进行前序遍历
        Deque<String> stk = new ArrayDeque<>();
        stk.push(king);
        while (!stk.isEmpty()) {
            String x = stk.pop();
            // 未去世成员加入继承顺序列表
            if (!dead.contains(x)) {
                ans.add(x);
            }
            List<String> children = g.getOrDefault(x, List.of());
            // 逆序压栈使先出生的孩子先弹出
            for (int i = children.size() - 1; i >= 0; --i) {
                stk.push(children.get(i));
            }
        }
        return ans;
    }
}

/**
 * Your ThroneInheritance object will be instantiated and called as such:
 * ThroneInheritance obj = new ThroneInheritance(kingName);
 * obj.birth(parentName,childName);
 * obj.death(name);
 * List<String> param_3 = obj.getInheritanceOrder();
 */
