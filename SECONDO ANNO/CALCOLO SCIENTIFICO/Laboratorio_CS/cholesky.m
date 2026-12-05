function[H]  = cholesky(A) 
    n = length(A);
    H = zeros(n,n);
    for i=1:n   
        for j=1:i 
            if i == j 
                H(i,j) = sqrt(A(i,j) - sum((H(j,1:j-1).^2)));
            else
                somma = sum(H(i,1:j-1) .* H(j,1:j-1));
                H(i,j) = (A(i,j) - somma)/H(j,j);
            end 
        end     
    end         
end            