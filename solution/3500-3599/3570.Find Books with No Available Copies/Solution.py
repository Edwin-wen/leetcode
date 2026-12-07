# ============================================================================
# 3570. 查找无可用副本的书籍 - 方法一：分组统计 + 连接查询
# 【题目描述】
# 表：library_books
#
# +------------------+---------+
# | Column Name | Type |
# +------------------+---------+
# | book_id | int |
# | title | varchar |
# | author | varchar |
# | genre | varchar |
# | publication_year | int |
# | total_copies | int |
# +------------------+---------+
# book_id 是这张表的唯一主键。
# 每一行包含图书馆中一本书的信息，包括图书馆拥有的副本总数。
#
# 表：borrowing_records
#
# +---------------+---------+
# | Column Name | Type |
# +---------------+---------+
# | record_id | int |
# | book_id | int |
# | borrower_name | varchar |
# | borrow_date | date |
# | return_date | date |
# +---------------+---------+
# record_id 是这张表的唯一主键。
# 每一行代表一笔借阅交易并且如果这本书目前被借出并且还没有被归还，return_date 为 NULL。
#
# 编写一个解决方案以找到 所有 当前被借出（未归还） 且图书馆中 无可用副本 的书籍。
#
# - 如果存在一条借阅记录，其 return_date 为 NULL，那么这本书被认为 当前是借出的。
#
# 返回结果表按当前借阅者数量 降序 排列，然后按书名 升序 排列。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# library_books 表：
#
# +---------+------------------------+------------------+----------+------------------+--------------+
# | book_id | title | author | genre | publication_year | total_copies |
# +---------+------------------------+------------------+----------+------------------+--------------+
# | 1 | The Great Gatsby | F. Scott | Fiction | 1925 | 3 |
# | 2 | To Kill a Mockingbird | Harper Lee | Fiction | 1960 | 3 |
# | 3 | 1984 | George Orwell | Dystopian| 1949 | 1 |
# | 4 | Pride and Prejudice | Jane Austen | Romance | 1813 | 2 |
# | 5 | The Catcher in the Rye | J.D. Salinger | Fiction | 1951 | 1 |
# | 6 | Brave New World | Aldous Huxley | Dystopian| 1932 | 4 |
# +---------+------------------------+------------------+----------+------------------+--------------+
#
# borrowing_records 表：
#
# +-----------+---------+---------------+-------------+-------------+
# | record_id | book_id | borrower_name | borrow_date | return_date |
# +-----------+---------+---------------+-------------+-------------+
# | 1 | 1 | Alice Smith | 2024-01-15 | NULL |
# | 2 | 1 | Bob Johnson | 2024-01-20 | NULL |
# | 3 | 2 | Carol White | 2024-01-10 | 2024-01-25 |
# | 4 | 3 | David Brown | 2024-02-01 | NULL |
# | 5 | 4 | Emma Wilson | 2024-01-05 | NULL |
# | 6 | 5 | Frank Davis | 2024-01-18 | 2024-02-10 |
# | 7 | 1 | Grace Miller | 2024-02-05 | NULL |
# | 8 | 6 | Henry Taylor | 2024-01-12 | NULL |
# | 9 | 2 | Ivan Clark | 2024-02-12 | NULL |
# | 10 | 2 | Jane Adams | 2024-02-15 | NULL |
# +-----------+---------+---------------+-------------+-------------+
#
# 输出：
#
# +---------+------------------+---------------+-----------+------------------+-------------------+
# | book_id | title | author | genre | publication_year | current_borrowers |
# +---------+------------------+---------------+-----------+------------------+-------------------+
# | 1 | The Great Gatsby | F. Scott | Fiction | 1925 | 3 |
# | 3 | 1984 | George Orwell | Dystopian | 1949 | 1 |
# +---------+------------------+---------------+-----------+------------------+-------------------+
#
# 解释：
#
# - The Great Gatsby (book_id = 1)：
#
# - 总副本数：3
#
# - 当前被 Alice Smith，Bob Johnson 和 Grace Miller 借阅（3 名借阅者）
#
# - 可用副本数：3 - 3 = 0
#
# - 因为 available_copies = 0，所以被包含
#
# - 1984 (book_id = 3):
#
# - 总副本数：1
#
# - 当前被 David Brown 借阅（1 名借阅者）
#
# - 可用副本数：1 - 1 = 0
#
# - 因为 available_copies = 0，所以被包含
#
# - 未被包含的书：
#
# - To Kill a Mockingbird (book_id = 2)：总副本数 = 3，当前借阅者 = 2，可用副本 = 1
#
# - Pride and Prejudice (book_id = 4)：总副本数 = 2，当前借阅者 = 1，可用副本 = 1
#
# - The Catcher in the Rye (book_id = 5)：总副本数 = 1，当前借阅者 = 0，可用副本 = 1
#
# - Brave New World (book_id = 6)：总副本数 = 4，当前借阅者 = 1，可用副本 = 3
#
# - 结果顺序：
#
# - The Great Gatsby 有 3 名当前借阅者，排序第一
#
# - 1984 有 1 名当前借阅者，排序第二
#
# 输出表以 current_borrowers 降序排序，然后以 book_title 升序排序。
#
# 【算法思路】
# 「无可用副本」等价于某本书当前未归还（return_date 为 NULL）的借阅记录数恰好等于该书的总副本数 total_copies。
# 先筛选未归还记录并按 book_id 分组计数得到 current_borrowers，再与 library_books 内连接并过滤 current_borrowers == total_copies，最后按借阅数降序、书名升序排序输出。
# 【图示推演】
# borrowing_records 过滤 return_date IS NULL -> 按 book_id 分组计数得 T(book_id, current_borrowers)
# library_books ⋈ T (ON book_id) -> 筛 current_borrowers = total_copies
# 按 current_borrowers DESC, title ASC 排序输出指定 6 列。
# 【复杂度分析】
# 时间复杂度：O(M + N log N)，M 为借阅记录数，N 为书籍数（主要开销在分组聚合、连接与结果排序）。
# 空间复杂度：O(N)，用于存储按书籍聚合后的借阅计数中间结果。
# ============================================================================

import pandas as pd


def find_books_with_no_available_copies(
    library_books: pd.DataFrame, borrowing_records: pd.DataFrame
) -> pd.DataFrame:
    current_borrowers = (
        # 筛选 return_date 为空的未归还借阅记录并按 book_id 统计当前借阅数
        borrowing_records[borrowing_records["return_date"].isna()]
        .groupby("book_id")
        .size()
        .rename("current_borrowers")
        .reset_index()
    )

    # 与图书信息表按 book_id 内连接
    merged = library_books.merge(current_borrowers, on="book_id", how="inner")
    # 过滤出当前借阅数等于总副本数的无可用副本书籍
    fully_borrowed = merged[merged["current_borrowers"] == merged["total_copies"]]
    # 按当前借阅数降序、书名升序排列
    fully_borrowed = fully_borrowed.sort_values(
        by=["current_borrowers", "title"], ascending=[False, True]
    )

    cols = [
        "book_id",
        "title",
        "author",
        "genre",
        "publication_year",
        "current_borrowers",
    ]
    return fully_borrowed[cols].reset_index(drop=True)
