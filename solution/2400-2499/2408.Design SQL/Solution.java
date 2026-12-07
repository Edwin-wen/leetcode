// clang-format off
// ============================================================================
// 2408. 设计 SQL - 方法一：哈希表模拟
// 【题目描述】
// 给定两个字符串数组 names 和 columns，大小都为 n。其中 names[i] 是第 i 个表的名称，columns[i] 是第 i 个表的列数。
//
// 您需要实现一个支持以下 操作 的类：
//
// - 在特定的表中 插入 一行。插入的每一行都有一个 id。id 是使用自动递增方法分配的，其中第一个插入行的 id 为 1，同一个表中的后续其他行的 id 为上一个插入行的 id (即使它已被删除) 加 1。
//
// - 从指定表中 删除 一行。注意，删除一行 不会 影响下一个插入行的 id。
//
// - 从任何表中 查询 一个特定的单元格并返回其值。
//
// - 从任何表以 csv 格式 导出 所有行。
//
// 实现 SQL 类:
//
// - SQL(String[] names, int[] columns)
//
// - 创建 n 个表。
//
// - bool ins(String name, String[] row)
//
// - 将 row 插入表 name 中并返回 true。
//
// - 如果 row.length 不 匹配列的预期数量，或者 name 不是 一个合法的表，不进行任何插入并返回 false。
//
// - void rmv(String name, int rowId, int columnId)
//
// - 从表 name 中移除行 rowId。
//
// - 如果 name 不是 一个合法的表或者没有 id 为 rowId 的行，不进行删除。
//
// - String sel(String name, int rowId, int columnId)
//
// - 返回表 name 中位于特定的 rowId 和 columnId 的单元格的值。
//
// - 如果 name 不是 一个合法的表，或者单元格 (rowId, columnId) 不合法，返回 "<null>"。
//
// - String[] exp(String name)
//
// - 返回表 name 中出现的行。
//
// - 如果 name 不是 一个合法的表，返回一个空数组。每一行以字符串表示，每个单元格的值（包括 行的 id）以 "," 分隔。
//
// 示例 1：
//
// 输入：
//
// ["SQL","ins","sel","ins","exp","rmv","sel","exp"]
// [[["one","two","three"],[2,3,1]],["two",["first","second","third"]],["two",1,3],["two",["fourth","fifth","sixth"]],["two"],["two",1],["two",2,2],["two"]]
//
// 输出：
//
// [null,true,"third",true,["1,first,second,third","2,fourth,fifth,sixth"],null,"fifth",["2,fourth,fifth,sixth"]]
//
// 解释：
//
//  // 创建 3 张表。
// SQL sql = new SQL(["one", "two", "three"], [2, 3, 1]);
//
//  // 将 id 为 1 的行添加到表 "two"。返回 True。
// sql.ins("two", ["first", "second", "third"]);
//
//  // 从表 "two" 中 id 为 1 的行
//  // 其中第 3 列返回值 "third"。
// sql.sel("two", 1, 3);
//
//  // 将另外一个 id 为 2 的行添加到表 "two"。返回 True。
// sql.ins("two", ["fourth", "fifth", "sixth"]);
//
//  // 导出表 "two" 的行。
//  // 目前表中有两行 id 为 1 和 2 。
// sql.exp("two");
//
//  // 删除表 "two" 当中的第一行。注意第二行的 id
//  // 依然为 2。
// sql.rmv("two", 1);
//
//  // 从表 "two" 中 id 为 2 的行
//  // 其中第 2 列返回值 "fifth"。
// sql.sel("two", 2, 2);
//
//  // 导出表 "two" 的行。
//  // 目前表中有一行 id 为 2。
// sql.exp("two");
//
// 示例 2：
//
// 输入：
//
// ["SQL","ins","sel","ins","exp","rmv","sel","exp"]
// [[["one","two","three"],[2,3,1]],["two",["first","second","third"]],["two",1,3],["two",["fourth","fifth","sixth"]],["two"],["two",1],["two",2,2],["two"]]
//
// 输出：
//
// [null,true,"third",true,["1,first,second,third","2,fourth,fifth,sixth"],null,"fifth",["2,fourth,fifth,sixth"]]
//
// 解释：
//
//  // 创建 3 张表
// SQL sQL = new SQL(["one", "two", "three"], [2, 3, 1]);
//
//  // 将 id 为 1 的行添加到表 "two"。返回 True。
// sQL.ins("two", ["first", "second", "third"]);
//
//  // 从表 "two" 中 id 为 1 的行
//  // 其中第 3 列返回值 "third"。
// sQL.sel("two", 1, 3);
//
//  // 删除表 "two" 的第一行。
// sQL.rmv("two", 1);
//
//  // 返回 "<null>" 因为 id 为 1 的单元格
//  // 已经从表 "two" 中删除。
// sQL.sel("two", 1, 2);
//
//  // 返回 False 因为列的数量不正确。
// sQL.ins("two", ["fourth", "fifth"]);
//
//  // 将 id 为 2 的行添加到表 "two"。返回 True。
// sQL.ins("two", ["fourth", "fifth", "sixth"]);
//
// 提示:
//
// - n == names.length == columns.length
//
// - 1 <= n <= 10^4
//
// - 1 <= names[i].length, row[i].length, name.length <= 10
//
// - names[i], row[i], name 由小写英文字母组成。
//
// - 1 <= columns[i] <= 10
//
// - 1 <= row.length <= 10
//
// - 所有的 names[i] 都是 不同 的。
//
// - 最多调用 ins 和 rmv 2000 次。
//
// - 最多调用 sel 10^4 次。
//
// - 最多调用 exp 500 次。
//
// 进阶：如果表因多次删除而变得稀疏，您会选择哪种方法？为什么？考虑对内存使用和性能的影响。
//
// 【算法思路】
// 为每张表维护三份信息：列数 cols[name]、下一个自增行号 nxt[name]（从 1 开始，删除行不回退），以及行号到行数据的映射 rows[name][rowId]。
// ins 校验表存在且列数匹配后写入并自增行号；rmv 直接从映射中删除指定 rowId；sel 校验表、行、列均合法后返回单元格否则返回「<null>」；exp 按 rowId 升序将所有现存行拼接为 CSV 格式。
// 【图示推演】
// 建表 one(2列)：cols[one]=2, nxt[one]=1, rows[one]={}
//   ins(one, [a, b]) -> id=1, rows[one]={1:[a,b]}, nxt=2
//   ins(one, [c, d]) -> id=2, rows[one]={1:[a,b], 2:[c,d]}, nxt=3
//   rmv(one, 1)      -> rows[one]={2:[c,d]} (nxt 仍为 3)
//   exp(one)         -> [「2,c,d」]
// 【复杂度分析】
// 时间复杂度：ins/rmv/sel 均为均摊 O(1)（C++ 用有序 map 为 O(log R)）；exp 为 O(R log R + C)，其中 R 为现存行数，C 为导出总单元格数。
// 空间复杂度：O(总插入单元格数)，用于存储各表现存数据。
// ============================================================================
// clang-format on

class SQL {
    private final Map<String, Integer> cols = new HashMap<>();
    private final Map<String, Map<Integer, List<String>>> rows = new HashMap<>();
    private final Map<String, Integer> nxt = new HashMap<>();

    public SQL(String[] names, int[] columns) {
        for (int i = 0; i < names.length; ++i) {
            cols.put(names[i], columns[i]);
            rows.put(names[i], new HashMap<>());
            nxt.put(names[i], 1);
        }
    }

    public boolean ins(String name, String[] row) {
        // 校验表名与列数合法性，分配自增行号写入
        if (!cols.containsKey(name) || row.length != cols.get(name)) {
            return false;
        }
        int id = nxt.get(name);
        rows.get(name).put(id, Arrays.asList(row));
        nxt.put(name, id + 1);
        return true;
    }

    public void rmv(String name, int rowId) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table != null) {
            table.remove(rowId);
        }
    }

    public String sel(String name, int rowId, int columnId) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table == null || !table.containsKey(rowId)) {
            return "<null>";
        }
        List<String> row = table.get(rowId);
        // 校验列号在 [1, row.size()] 范围内
        if (columnId < 1 || columnId > row.size()) {
            return "<null>";
        }
        return row.get(columnId - 1);
    }

    public String[] exp(String name) {
        Map<Integer, List<String>> table = rows.get(name);
        if (table == null) {
            return new String[0];
        }
        List<Integer> ids = new ArrayList<>(table.keySet());
        // 对现存行号排序后按 CSV 格式拼接导出
        Collections.sort(ids);
        String[] ans = new String[ids.size()];
        for (int i = 0; i < ids.size(); ++i) {
            int id = ids.get(i);
            ans[i] = id + "," + String.join(",", table.get(id));
        }
        return ans;
    }
}

/**
 * Your SQL object will be instantiated and called as such:
 * SQL obj = new SQL(names, columns);
 * boolean param_1 = obj.ins(name,row);
 * obj.rmv(name,rowId);
 * String param_3 = obj.sel(name,rowId,columnId);
 * String[] param_4 = obj.exp(name);
 */
