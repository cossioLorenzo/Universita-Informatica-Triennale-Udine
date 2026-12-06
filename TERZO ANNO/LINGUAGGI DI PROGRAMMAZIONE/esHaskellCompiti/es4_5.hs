-- 5. Si scriva una funzione toList che calcola la lista ordinata degli elementi di un BST,
--    prima in modo diretto con (++) e poi in tempo lineare, con un parametro di accumulo.
--    Combinandola con fromList si ottenga una funzione treeSort di ordinamento di liste
--    (con eliminazione dei duplicati).
--    toList t1 == [1,2,3,4,5,6,8]
--    treeSort [3,1,4,1,5,9,2,6] == [1,2,3,4,5,6,9]
--

data BST a = Void | Node a (BST a) (BST a)
  deriving (Eq, Show)

leaf x = Node x Void Void
t1 = Node 5 (Node 2 (leaf 1) (Node 4 (leaf 3) Void)) (Node 8 (leaf 6) Void)

-- copia del fromList dell'esercizio 4.4
insert :: Ord a => a -> BST a -> BST a
insert a Void = leaf a
insert a (Node n l r) | a > n     = (Node n l (insert a r))
                      | a < n     = (Node n (insert a l) r)
                      | otherwise = (Node n l r)
fromList xs = foldl (\acc x -> (insert x acc)) Void xs
--

--visite in order
-- toList con ++
slowToList :: Ord a => BST a -> [a]
slowToList Void = []
slowToList (Node n l r) = slowToList l ++ (n: slowToList r)

--toList ricorsivo con par. di accumulo
toList t = funAux t []
  where
    funAux Void z = z
    funAux (Node n l r) z = funAux l (n : funAux r z)

treeSort :: Ord a => [a] -> [a]
treeSort xs = toList (fromList xs)

-- done
