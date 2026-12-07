// clang-format off
// ============================================================================
// 1169. 查询无效交易 - 方法一：哈希表 + 模拟
//
// 【题目描述】
// 如果出现下述两种情况，交易 可能无效：
//
// - 交易金额超过 $1000
//
// - 或者，它和 另一个城市 中 同名 的另一笔交易相隔不超过 60 分钟（包含 60 分钟整）
//
// 给定字符串数组交易清单 transaction 。每个交易字符串 transactions[i] 由一些用逗号分隔的值组成，这些值分别表示交易的名称，时间（以分钟计），金额以及城市。
//
// 返回 transactions，返回可能无效的交易列表。你可以按 任何顺序 返回答案。
//
// 示例 1：
//
// 输入：transactions = ["alice,20,800,mtv","alice,50,100,beijing"]
// 输出：["alice,20,800,mtv","alice,50,100,beijing"]
// 解释：第一笔交易是无效的，因为第二笔交易和它间隔不超过 60 分钟、名称相同且发生在不同的城市。同样，第二笔交易也是无效的。
//
// 示例 2：
//
// 输入：transactions = ["alice,20,800,mtv","alice,50,1200,mtv"]
// 输出：["alice,50,1200,mtv"]
//
// 示例 3：
//
// 输入：transactions = ["alice,20,800,mtv","bob,50,1200,mtv"]
// 输出：["bob,50,1200,mtv"]
//
// 提示：
//
// - transactions.length <= 1000
//
// - 每笔交易 transactions[i] 按 "{name},{time},{amount},{city}" 的格式进行记录
//
// - 每个交易名称 {name} 和城市 {city} 都由小写英文字母组成，长度在 1 到 10 之间
//
// - 每个交易时间 {time} 由一些数字组成，表示一个 0 到 1000 之间的整数
//
// - 每笔交易金额 {amount} 由一些数字组成，表示一个 0 到 2000 之间的整数
//
// 【算法思路】
// 按顺序解析每笔交易的姓名、时间、金额和城市，并以姓名为键将 (time, city, index) 三元组存入哈希表。
// 若当前交易金额大于 1000，则直接标记其下标为无效；同时遍历同名历史交易，若城市不同且时间差 <= 60，则将双方下标都加入无效集合。
// 最后遍历去重后的无效下标集合，返回对应的原始交易字符串。
//
// 【图示推演】
// transactions = [「alice,20,800,mtv」, 「alice,50,100,beijing」]
// i=0: d[「alice」]=[(20,mtv,0)], amount=800<=1000, 同组无冲突 -> idx={}
// i=1: d[「alice」]=[(20,mtv,0),(50,beijing,1)]
//      与 (20,mtv,0) 对比: beijing!=mtv 且 |50-20|=30<=60 -> idx={0, 1}
// 输出 transactions[0], transactions[1]
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，最坏情况下所有交易同名且逐一两两比对；空间复杂度 O(n)，用于哈希表与下标集合。
// ============================================================================
// clang-format on

class Solution {
    public List<String> invalidTransactions(String[] transactions) {
        // d 按姓名分组记录 (时间, 城市, 下标)，idx 去重保存无效下标
        Map<String, List<Item>> d = new HashMap<>();
        Set<Integer> idx = new HashSet<>();
        for (int i = 0; i < transactions.length; ++i) {
            var e = transactions[i].split(",");
            String name = e[0];
            int time = Integer.parseInt(e[1]);
            int amount = Integer.parseInt(e[2]);
            String city = e[3];
            d.computeIfAbsent(name, k -> new ArrayList<>()).add(new Item(time, city, i));
            // 规则 1：金额超过 1000 时直接将当前下标加入无效集合
            if (amount > 1000) {
                idx.add(i);
            }
            // 规则 2：遍历同名交易列表，异地且时间差 <= 60 则双方都标记无效
            for (Item item : d.get(name)) {
                if (!city.equals(item.city) && Math.abs(time - item.t) <= 60) {
                    idx.add(i);
                    idx.add(item.i);
                }
            }
        }
        List<String> ans = new ArrayList<>();
        // 收集所有无效下标对应的交易记录
        for (int i : idx) {
            ans.add(transactions[i]);
        }
        return ans;
    }
}

class Item {
    int t;
    String city;
    int i;

    Item(int t, String city, int i) {
        this.t = t;
        this.city = city;
        this.i = i;
    }
}