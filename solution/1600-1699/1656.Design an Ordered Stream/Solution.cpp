// clang-format off
// ============================================================================
// 1656. 设计有序流 - 方法一：数组模拟
//
// 【题目描述】
// 有 n 个 (id, value) 对，其中 id 是 1 到 n 之间的一个整数，value 是一个字符串。不存在 id 相同的两个 (id, value) 对。
//
// 设计一个流，以 任意 顺序获取 n 个 (id, value) 对，并在多次调用时 按 id 递增的顺序 返回一些值。
//
// 实现 OrderedStream 类：
//
// - OrderedStream(int n) 构造一个能接收 n 个值的流，并将当前指针 ptr 设为 1 。
//
// - String[] insert(int id, String value) 向流中存储新的 (id, value) 对。存储后：
//
// - 如果流存储有 id = ptr 的 (id, value) 对，则找出从 id = ptr 开始的 最长 id 连续递增序列 ，并 按顺序 返回与这些 id 关联的值的列表。然后，将 ptr 更新为最后那个 id + 1 。
//
// -
//
// 否则，返回一个空列表。
//
// 示例：
//
// [图示见题面]
//
// 输入
// ["OrderedStream", "insert", "insert", "insert", "insert", "insert"]
// [[5], [3, "ccccc"], [1, "aaaaa"], [2, "bbbbb"], [5, "eeeee"], [4, "ddddd"]]
// 输出
// [null, [], ["aaaaa"], ["bbbbb", "ccccc"], [], ["ddddd", "eeeee"]]
//
// 解释
// OrderedStream os= new OrderedStream(5);
// os.insert(3, "ccccc"); // 插入 (3, "ccccc")，返回 []
// os.insert(1, "aaaaa"); // 插入 (1, "aaaaa")，返回 ["aaaaa"]
// os.insert(2, "bbbbb"); // 插入 (2, "bbbbb")，返回 ["bbbbb", "ccccc"]
// os.insert(5, "eeeee"); // 插入 (5, "eeeee")，返回 []
// os.insert(4, "ddddd"); // 插入 (4, "ddddd")，返回 ["ddddd", "eeeee"]
//
// 提示：
//
// - 1
//
// - 1
//
// - value.length == 5
//
// - value 仅由小写字母组成
//
// - 每次调用 insert 都会使用一个唯一的 id
//
// - 恰好调用 n 次 insert
//
// 【算法思路】
// 使用长度为 n + 1 的数组 data 按编号 1~n 存储字符串，指针 ptr 初始指向 1。
// 每次调用 insert(idKey, value) 时，先将 value 存入 data[idKey]；
// 然后只要 ptr 未越界且 data[ptr] 非空，就不断将 data[ptr] 加入结果列表并将 ptr 右移一位。
//
// 【图示推演】
// 示例：n = 5，ptr = 1
//   insert(3, c): data=[_, _, _, c, _, _]，data[1] 空 -> 返回 []，ptr=1
//   insert(1, a): data=[_, a, _, c, _, _]，连续输出 [a] -> ptr=2
//   insert(2, b): data=[_, a, b, c, _, _]，连续输出 [b, c] -> ptr=4
//
// 【复杂度分析】
// 时间复杂度：均摊 O(1)，n 次插入过程中指针 ptr 总共最多右移 n 次，总时间 O(n)。
// 空间复杂度：O(n)，数组 data 存储最多 n 个字符串。
// ============================================================================
// clang-format on

class OrderedStream {
public:
    OrderedStream(int n) {
        // 初始化流指针 ptr 为 1，数组按 1~n 索引
        ptr = 1;
        data = vector<string>(n + 1);
    }

    vector<string> insert(int idKey, string value) {
        // 将新值存入对应编号位置
        data[idKey] = value;
        vector<string> ans;
        // 从 ptr 起连续取出所有已到达的非空元素并推进 ptr
        while (ptr < data.size() && !data[ptr].empty()) {
            ans.push_back(data[ptr++]);
        }
        return ans;
    }

private:
    int ptr;
    vector<string> data;
};

/**
 * Your OrderedStream object will be instantiated and called as such:
 * OrderedStream* obj = new OrderedStream(n);
 * vector<string> param_1 = obj->insert(idKey,value);
 */
