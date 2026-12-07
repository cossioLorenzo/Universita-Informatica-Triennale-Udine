-- 3. Si scriva una funzione toList che calcola la lista delle stringhe di un trie in ordine
--    lessicografico, sia con una list comprehension sia con concatMap.
--    toList dict == ["can","cane","casa","re","rete"]
data Trie = Trie Bool [(Char, Trie)]
  deriving (Eq, Show)

-- dict = fromList ["casa","cane","can","re","rete"]

toList :: Trie -> [String]

-- caso 1: il nodo non segna la fine di una parola 
toList (Trie False chld) = [ c:xs | (c, subTree) <- chld, xs <- toList subTree ]

-- caso 2: il nodo segna la fine di una parola
toList (Trie True chld) = "" : [ c:xs | (c, subTree) <- chld, xs <- toList subTree ]

-- "" : ... serve per avere [""] (lista contenente stringa vuota)


toList2 (Trie False chld) = concatMap funAux chld
toList2 (Trie True chld)  = "" : concatMap funAux chld

-- funAux: dato un singolo figlio (c, subtree),
-- restituisce tutte le parole di quel ramo con 'c' messo davanti.
funAux :: (Char, Trie) -> [String]
funAux (c, subtree) = map (c:) (toList2 subtree)

-- done
