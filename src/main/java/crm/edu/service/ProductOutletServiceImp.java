package crm.edu.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import crm.edu.dto.ProductOutletDTO;
import crm.edu.model.CompanyOutlet;
import crm.edu.model.ProductDetails;
import crm.edu.model.ProductOutlet;
import crm.edu.repository.CompanyOutletRepository;
import crm.edu.repository.ProductDetailsRepository;
import crm.edu.repository.ProductOutletRepository;
import jakarta.transaction.Transactional;

@Service
public class ProductOutletServiceImp implements ProductOutletService{

	 	@Autowired
	    private ProductOutletRepository outletRepo;

	    @Autowired
	    private ProductDetailsRepository productRepo;

	    @Autowired
	    private CompanyOutletRepository companyRepo;
	
	    @Override
		public ProductOutlet createProductOutlet(ProductOutletDTO outlet) {
			// TODO Auto-generated method stub
	    	ProductOutlet pOut=new ProductOutlet();
	    	ProductDetails product = productRepo.findById(outlet.getProduct().getProductCode())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
	    	CompanyOutlet company = companyRepo.findById(outlet.getCompanydata().getOutletId())
                   .orElseThrow(() -> new RuntimeException("Company outlet not found"));
	    	pOut.setProduct(product);
	    	pOut.setProductoutletId(outlet.getProductoutletId());
	    	pOut.setCompanydata(company);
	    	pOut.setProductAvailbility(outlet.getProductAvailbility());
	    	
	    	return outletRepo.save(pOut);
		}
	    
	    
	@Override
	public List<ProductOutletDTO> getAllProductOutlets() {
		// TODO Auto-generated method stub
		List<ProductOutlet> lst=outletRepo.findAll();
		List<ProductOutletDTO> dtolist=new ArrayList<>();
		
		for(ProductOutlet po:lst) {
			ProductOutletDTO dto=new ProductOutletDTO();
			dto.setProduct(po.getProduct());
			dto.setProductAvailbility(po.getProductAvailbility());
			dto.setProductoutletId(po.getProductoutletId());
			
			if (po.getCompanydata() != null) {
	            dto.setCompanydata(po.getCompanydata());
	        } else {
	            // Handle null companydata or skip
	            dto.setCompanydata(null);
	        }

			
			dtolist.add(dto);
		}
		
				
		return dtolist;
	}


//	@Override
//	public List<ProductOutlet> getOutletsByProductCode(String productCode) {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	public ProductOutletDTO updateProductOutlet(long productoutletId, ProductOutletDTO outlet) {
		// TODO Auto-generated method stub
		ProductOutlet updOut=outletRepo.findById(productoutletId).orElse(null);
		
		updOut.setProductAvailbility(outlet.getProductAvailbility());
		ProductDetails pro=productRepo.findById(outlet.getProduct().getProductCode()).orElse(null);
		
		CompanyOutlet cmp=companyRepo.findById(outlet.getCompanydata().getOutletId()).orElse(null);
		updOut.setProduct(pro);
		updOut.setCompanydata(cmp);
		
		outletRepo.save(updOut);
		
		return outlet;
	}

	@Override
	public ProductOutletDTO deleteProductOutlet(long productoutletId) {
		// TODO Auto-generated method stub
		ProductOutlet getval=outletRepo.findById(productoutletId).orElse(null);
		ProductOutletDTO dto=new ProductOutletDTO();
		dto.setProductoutletId(getval.getProductoutletId());
		outletRepo.deleteById(productoutletId);
		
		return dto;
	}

	
	@Override
	@Transactional 
	public void assignProductQuantityToOutlet(long productCode, int outletId, int quantityAssigned) {
	    ProductDetails product = productRepo.findById(productCode)
	        .orElseThrow(() -> new RuntimeException("Product not found"));
	    CompanyOutlet outlet = companyRepo.findById(outletId)
	        .orElseThrow(() -> new RuntimeException("Outlet not found"));

	    if (product.getTotalQuantity() < quantityAssigned) {
	        throw new IllegalArgumentException("Not enough quantity available");
	    }

	    product.setTotalQuantity(product.getTotalQuantity() - quantityAssigned);
	    productRepo.save(product);

	    ProductOutlet productOutlet = new ProductOutlet();
	    productOutlet.setProduct(product);
	    productOutlet.setCompanydata(outlet);
	    productOutlet.setProductAvailbility(quantityAssigned);
	    outletRepo.save(productOutlet);
	}

}