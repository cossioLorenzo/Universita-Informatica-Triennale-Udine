-- 11. Un albero binario è perfetto se per ogni nodo i due sottoalberi hanno la stessa altezza. Si
--     scriva un predicato isPerfect usando fold con un risultato di tipo Maybe Int: Nothing
--     se il sottoalbero non è perfetto, altrimenti la sua altezza. Per confronto, si scriva anche la
--     versione diretta che usa height: qual è il suo costo?
--
--     isPerfect (fromList [4,2,6,1,3,5,7]) == True
--     isPerfect t1 == False

data BST a = Void | Node a (BST a) (BST a)
  deriving (Eq, Show)

leaf x = Node x Void Void
t1 = Node 5 (Node 2 (leaf 1) (Node 4 (leaf 3) Void)) (Node 8 (leaf 6) Void)

fold :: (a -> b -> b -> b) -> b -> BST a -> b
fold _ z Void         = z
fold f z (Node x l r) = f x (fold f z l) (fold f z r)
-- se un nodo è void restituisco accumulatore
-- se un nodo non è void restituisco la funzione applicata sul valore del nodo e sui due accumulatori calcolati ricorsivamente
--
isPerfect :: BST a -> Bool
isPerfect x = case m of    -- m è l'altezza
  Just m -> True
  Nothing -> False
  where 
    m = fold f (Just 0) x 
      where
        f :: a -> Maybe Int -> Maybe Int -> Maybe Int   --accumulatore è (Maybe int) dove l'Int è altezza dei sottoalberi, se esiste
        f y (Just hl) (Just hr) | hl == hr = Just (hl+1)
        f _ _ _ = Nothing                               --trovato un Nothing o altezze diverse nei figli


height :: BST a -> Int
height Void         = 0
height (Node _ l r) = 1 + max (height l) (height r)

isPerfect2 :: BST a -> Bool
isPerfect2 Void         = True
isPerfect2 (Node _ l r) = height l == height r && isPerfect2 l && isPerfect2 r  

--isPerfect visita l'albero una volta per nodo, dalle fogli alla radice 
--isPerfect2 visita più volte alcuni nodi (prima con la chiamate height l e height r, poi ricorsivamente con isPerfect2 l (e r) che a loro volta chiameranno height
--
-- done

