--1. Si scrivano le funzioni size (numero di nodi), height (altezza, con altezza 0 per l’albero
--   vuoto) e countIf p t (numero di nodi il cui valore soddisfa il predicato p).
--   
--   size t1 == 7
--   height t1 == 4
--   countIf even t1 == 4

data BST a = Void | Node a (BST a) (BST a)
  deriving (Eq, Show)

size :: BST a -> Int
size Void = 0
size (Node _ l r) = 1 + size l + size r

height :: BST a -> Int
height Void = 0
height (Node _ l r) = 1 + max (height l) (height r)

countIf :: (a-> Bool) -> BST a -> Int
countIf _ Void = 0
countIf pred (Node n l r) | pred n     = 1 + countIf pred l + countIf pred r
                          | otherwise  = countIf pred l + countIf pred r

leaf x = Node x Void Void
t1 = Node 5 (Node 2 (leaf 1) (Node 4 (leaf 3) Void)) (Node 8 (leaf 6) Void)

-- done
