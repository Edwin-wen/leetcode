# ============================================================================
# 2408. 设计 SQL - 方法一：哈希表模拟
# 【算法思路】
# 为每张表维护三份信息：列数 cols[name]、下一个自增行号 nxt[name]（从 1 开始，删除行不回退），以及行号到行数据的映射 rows[name][rowId]。
# ins 校验表存在且列数匹配后写入并自增行号；rmv 直接从映射中删除指定 rowId；sel 校验表、行、列均合法后返回单元格否则返回「<null>」；exp 按 rowId 升序将所有现存行拼接为 CSV 格式。
# 【图示推演】
# 建表 one(2列)：cols[one]=2, nxt[one]=1, rows[one]={}
#   ins(one, [a, b]) -> id=1, rows[one]={1:[a,b]}, nxt=2
#   ins(one, [c, d]) -> id=2, rows[one]={1:[a,b], 2:[c,d]}, nxt=3
#   rmv(one, 1)      -> rows[one]={2:[c,d]} (nxt 仍为 3)
#   exp(one)         -> [「2,c,d」]
# 【复杂度分析】
# 时间复杂度：ins/rmv/sel 均为均摊 O(1)（C++ 用有序 map 为 O(log R)）；exp 为 O(R log R + C)，其中 R 为现存行数，C 为导出总单元格数。
# 空间复杂度：O(总插入单元格数)，用于存储各表现存数据。
# ============================================================================

class SQL:
    def __init__(self, names: list[str], columns: list[int]):
        self.cols = dict(zip(names, columns))
        self.rows = {name: {} for name in names}
        self.nxt = {name: 1 for name in names}

    def ins(self, name: str, row: list[str]) -> bool:
        # 校验表存在且列数一致，分配自增 id 插入行
        if name not in self.cols or len(row) != self.cols[name]:
            return False
        i = self.nxt[name]
        self.rows[name][i] = row
        self.nxt[name] = i + 1
        return True

    def rmv(self, name: str, rowId: int) -> None:
        if name in self.rows:
            self.rows[name].pop(rowId, None)

    def sel(self, name: str, rowId: int, columnId: int) -> str:
        row = self.rows.get(name, {}).get(rowId)
        # 表/行不存在或列号越界时返回「<null>」
        if row is None or columnId < 1 or columnId > len(row):
            return '<null>'
        return row[columnId - 1]

    def exp(self, name: str) -> list[str]:
        if name not in self.rows:
            return []
        return [
            # 按 rowId 升序拼接现存行的 CSV 字符串
            ','.join([str(i), *self.rows[name][i]]) for i in sorted(self.rows[name])
        ]


# Your SQL object will be instantiated and called as such:
# obj = SQL(names, columns)
# param_1 = obj.ins(name,row)
# obj.rmv(name,rowId)
# param_3 = obj.sel(name,rowId,columnId)
# param_4 = obj.exp(name)
