-- 4. Si scriva una funzione insert che inserisce un valore in un BST (lasciandolo invariato se
--    il valore è già presente) e, tramite foldl, una funzione fromList che costruisce un BST
--    inserendo nell’ordine gli elementi di una lista. Come cambia l’albero se si usa foldr?
--    fromList [5,2,8,1,4,6,3] == t1
--
data BST a = Void | Node a (BST a) (BST a)
  deriving (Eq, Show)

leaf x = Node x Void Void
t1 = Node 5 (Node 2 (leaf 1) (Node 4 (leaf 3) Void)) (Node 8 (leaf 6) Void)

insert :: Ord a => a -> BST a -> BST a
insert a Void = leaf a
insert a (Node n l r) | a > n     = (Node n l (insert a r))
                      | a < n     = (Node n (insert a l) r)
                      | otherwise = (Node n l r)

fromList :: Ord a => [a] -> BST a 
fromList xs = foldl (\acc x -> (insert x acc)) Void xs

-- utilizzando foldr l'inserimento avviene da dx vs sx, ottenendo ovviamente un bst diverso
fromList2 xs = foldr (\x acc -> (insert x acc)) Void xs

-- done 
