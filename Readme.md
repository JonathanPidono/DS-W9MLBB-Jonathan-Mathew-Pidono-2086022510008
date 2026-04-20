# Observation Questions

1. What is the root node in this program?
= Kalau dalam program ini, root nodenya adalah item defense final seperti Dominance Ice, Athena's Shield. Node ini menjadi titik awal karena node ini tidak terdapat Parent tetapi memiliki Child

2. Which nodes are leaf nodes?
= Kalau dalam program ini, leaf nodenya adalah bahan dasarnya item defense karena mereka tidak bisa dibuat lebih lanjut yang berarti tidak memiliki Children. Contohnya, Healing Necklace, Hero's Ring

3. Why is children stored as a List<ItemNode> instead of a single variable?
= Karena sebuah item mungkin perlukan lebih dari 1 item untuk dibentuk. Contohnya, Guardian Helmet memiliki tiga anak yaitu, dua node Ares Belt dan satu Healing Necklace.

4. What is the difference between a linear structure and a tree structure in this example?
= Perbedaan antara Linear Structure dan Tree Structure adalah kalau Linear Structure hanya memiliki satu jalur artinya pembuatan suatu item hanya dalam satu urutan tidak memiliki cabang. Sedangkan Tree Structure bercabang, ini sangat cocok untuk program build item defense mlbb, karena sebuah item dapat dibentuk menggunkan beberapa item lebih kecil

5. How does recursion help when working with trees?
= Kalau rekursi dalam kode ini bagus untuk Tree karena setiap subtree itu sendiri merupakan sebuah Tree. Maksudnya ketika sebuah metode seperti printTree() atau countNodes() dipanggil pada sebuah node, metode tersebut hanya memanggil dirinya sendiri pada setiap anak dan setiap anak tersebut melakukan hal yang sama pada anak-anaknya sendiri, hingga mencapai node Leaf.

6. What path is printed when searching for Corrosion Scythe?
= Tidak ada yang dicetak. Corrosion Scythe bukan item pertahanan dan tidak ada di mana pun dalam Tree. Metode findPath() akan menelusuri semua node, gagal menemukan kecocokan, dan program akan mencetak ""Corrosion Scythe" tidak ditemukan dalam resep [item name]". Dalam program ini item defense final termasuk root node seperti Corrosion Scythe, karena program ini bertujuan untuk memperlihatkan item yang diperlukan untuk membuat item inputan user.

# Reflection
Struktur pohon jauh lebih cocok daripada array untuk merepresentasikan kemungkinan pembelian item karena secara alami mencerminkan cara kerja pembuatan item sebenarnya secara hierarkis dan bercabang. Array hanya dapat menyimpan item dalam urutan datar dan berurutan, yang berarti Anda memerlukan bidang tambahan atau tabel pencarian terpisah hanya untuk menyatakan hubungan antara item akhir dan komponennya. Dengan pohon, hubungan tersebut dibangun langsung ke dalam struktur: setiap ItemNode menyimpan daftar anak-anaknya sendiri, sehingga membaca pohon tersebut langsung memberi tahu Anda terbuat dari apa suatu item di setiap level. Ini sangat penting ketika item seperti Radiant Armor membutuhkan item perantara (Silence Robe) yang sendiri membutuhkan dua komponen lain kedalaman ketergantungan yang tidak dapat direpresentasikan dengan rapi oleh array datar.